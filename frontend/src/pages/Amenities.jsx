import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { toast } from 'react-toastify';
import { useForm } from 'react-hook-form';
import {
  Box,
  Typography,
  Button,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  IconButton,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  CircularProgress
} from '@mui/material';
import {
  Add as AddIcon,
  Edit as EditIcon,
  Delete as DeleteIcon
} from '@mui/icons-material';

const Amenities = () => {
  const [amenities, setAmenities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [open, setOpen] = useState(false);
  const [currentAmenity, setCurrentAmenity] = useState(null);

  const { register, handleSubmit, reset, formState: { errors } } = useForm();

  const fetchAmenities = async () => {
    setLoading(true);
    try {
      const response = await api.get('/api/amenities');
      setAmenities(response.data || []);
    } catch (error) {
      toast.error('Failed to retrieve amenities.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAmenities();
  }, []);

  const handleOpen = (amenity = null) => {
    setCurrentAmenity(amenity);
    reset({
      name: amenity?.name || '',
      description: amenity?.description || ''
    });
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setCurrentAmenity(null);
  };

  const onSubmit = async (data) => {
    try {
      if (currentAmenity) {
        const response = await api.put(`/api/amenities/${currentAmenity.id}`, data);
        setAmenities(amenities.map(a => a.id === currentAmenity.id ? response.data : a));
        toast.success('Amenity updated successfully!');
      } else {
        const response = await api.post('/api/amenities', data);
        setAmenities([...amenities, response.data]);
        toast.success('Amenity created successfully!');
      }
      handleClose();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to save amenity.');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this amenity? It will be removed from all rooms.')) {
      try {
        await api.delete(`/api/amenities/${id}`);
        setAmenities(amenities.filter(a => a.id !== id));
        toast.success('Amenity deleted successfully!');
      } catch (error) {
        toast.error('Failed to delete amenity.');
      }
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h4" sx={{ fontWeight: 'bold' }}>Amenities Management</Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => handleOpen()} sx={{ borderRadius: 2 }}>
          Add Amenity
        </Button>
      </Box>

      {loading ? (
        <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
      ) : (
        <TableContainer component={Paper} sx={{ borderRadius: 3, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
          <Table sx={{ minWidth: 650 }}>
            <TableHead sx={{ bgcolor: 'action.hover' }}>
              <TableRow>
                <TableCell sx={{ fontWeight: 'bold' }}>Name</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Description</TableCell>
                <TableCell align="right" sx={{ fontWeight: 'bold' }}>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {amenities.map((a) => (
                <TableRow key={a.id} hover>
                  <TableCell sx={{ fontWeight: 'medium' }}>{a.name}</TableCell>
                  <TableCell>{a.description || 'N/A'}</TableCell>
                  <TableCell align="right">
                    <IconButton color="primary" onClick={() => handleOpen(a)}><EditIcon /></IconButton>
                    <IconButton color="error" onClick={() => handleDelete(a.id)}><DeleteIcon /></IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {amenities.length === 0 && (
                <TableRow>
                  <TableCell colSpan={3} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                    No amenities registered.
                  </TableCell>
                </TableRow>
              )}
            </TableBody>
          </Table>
        </TableContainer>
      )}

      {/* Add / Edit Dialog */}
      <Dialog open={open} onClose={handleClose} maxWidth="xs" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>
          {currentAmenity ? 'Edit Amenity' : 'Add Amenity'}
        </DialogTitle>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogContent dividers>
            <TextField
              margin="dense"
              fullWidth
              label="Amenity Name"
              placeholder="e.g. WiFi, Air Conditioning, Breakfast"
              error={!!errors.name}
              helperText={errors.name?.message}
              {...register('name', { required: 'Amenity name is required' })}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Description"
              multiline
              rows={3}
              {...register('description')}
            />
          </DialogContent>
          <DialogActions sx={{ p: 2.5 }}>
            <Button onClick={handleClose} color="inherit">Cancel</Button>
            <Button type="submit" variant="contained">Save</Button>
          </DialogActions>
        </form>
      </Dialog>
    </Box>
  );
};

export default Amenities;
