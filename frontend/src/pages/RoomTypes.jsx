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

const RoomTypes = () => {
  const [roomTypes, setRoomTypes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [open, setOpen] = useState(false);
  const [currentRoomType, setCurrentRoomType] = useState(null);

  const { register, handleSubmit, reset, formState: { errors } } = useForm();

  const fetchRoomTypes = async () => {
    setLoading(true);
    try {
      const response = await api.get('/api/room-types');
      setRoomTypes(response.data || []);
    } catch (error) {
      toast.error('Failed to retrieve room types.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchRoomTypes();
  }, []);

  const handleOpen = (roomType = null) => {
    setCurrentRoomType(roomType);
    reset({
      name: roomType?.name || '',
      capacity: roomType?.capacity || '',
      price: roomType?.price || '',
      description: roomType?.description || ''
    });
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setCurrentRoomType(null);
  };

  const onSubmit = async (data) => {
    try {
      if (currentRoomType) {
        const response = await api.put(`/api/room-types/${currentRoomType.id}`, data);
        setRoomTypes(roomTypes.map(rt => rt.id === currentRoomType.id ? response.data : rt));
        toast.success('Room type updated successfully!');
      } else {
        const response = await api.post('/api/room-types', data);
        setRoomTypes([...roomTypes, response.data]);
        toast.success('Room type created successfully!');
      }
      handleClose();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to save room type.');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this room type? Rooms of this type will lose reference.')) {
      try {
        await api.delete(`/api/room-types/${id}`);
        setRoomTypes(roomTypes.filter(rt => rt.id !== id));
        toast.success('Room type deleted successfully!');
      } catch (error) {
        toast.error('Failed to delete room type. Check if it is being referenced by rooms.');
      }
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h4" sx={{ fontWeight: 'bold' }}>Room Types Management</Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => handleOpen()} sx={{ borderRadius: 2 }}>
          Add Room Type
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
                <TableCell sx={{ fontWeight: 'bold' }}>Default Capacity (Guests)</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Base Price (Nightly)</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Description</TableCell>
                <TableCell align="right" sx={{ fontWeight: 'bold' }}>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {roomTypes.map((rt) => (
                <TableRow key={rt.id} hover>
                  <TableCell sx={{ fontWeight: 'medium' }}>{rt.name}</TableCell>
                  <TableCell>{rt.capacity} guests</TableCell>
                  <TableCell>${rt.price?.toFixed(2)}</TableCell>
                  <TableCell>{rt.description || 'N/A'}</TableCell>
                  <TableCell align="right">
                    <IconButton color="primary" onClick={() => handleOpen(rt)}><EditIcon /></IconButton>
                    <IconButton color="error" onClick={() => handleDelete(rt.id)}><DeleteIcon /></IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {roomTypes.length === 0 && (
                <TableRow>
                  <TableCell colSpan={5} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                    No room types configured.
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
          {currentRoomType ? 'Edit Room Type' : 'Add Room Type'}
        </DialogTitle>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogContent dividers>
            <TextField
              margin="dense"
              fullWidth
              label="Room Type Name"
              placeholder="e.g., Deluxe, Standard, Family, Suite"
              error={!!errors.name}
              helperText={errors.name?.message}
              {...register('name', { required: 'Room type name is required' })}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Capacity (Guests)"
              type="number"
              error={!!errors.capacity}
              helperText={errors.capacity?.message}
              {...register('capacity', { required: 'Capacity is required', min: { value: 1, message: 'Must be at least 1' } })}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Base Price"
              type="number"
              inputProps={{ step: '0.01' }}
              error={!!errors.price}
              helperText={errors.price?.message}
              {...register('price', { required: 'Base price is required', min: { value: 0, message: 'Price cannot be negative' } })}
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

export default RoomTypes;
