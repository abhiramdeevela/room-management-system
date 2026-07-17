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
  MenuItem,
  CircularProgress,
  Chip
} from '@mui/material';
import {
  Add as AddIcon,
  Edit as EditIcon,
  Delete as DeleteIcon
} from '@mui/icons-material';

const Properties = () => {
  const [properties, setProperties] = useState([]);
  const [loading, setLoading] = useState(true);
  const [open, setOpen] = useState(false);
  const [currentProperty, setCurrentProperty] = useState(null);

  const { register, handleSubmit, reset, setValue, formState: { errors } } = useForm();

  const fetchProperties = async () => {
    setLoading(true);
    try {
      const response = await api.get('/api/properties');
      setProperties(response.data || []);
    } catch (error) {
      toast.error('Failed to retrieve properties.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProperties();
  }, []);

  const handleOpen = (property = null) => {
    setCurrentProperty(property);
    reset({
      name: property?.name || '',
      ownerName: property?.ownerName || '',
      address: property?.address || '',
      contactNumber: property?.contactNumber || '',
      email: property?.email || '',
      description: property?.description || '',
      location: property?.location || '',
      status: property?.status || 'ACTIVE'
    });
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setCurrentProperty(null);
  };

  const onSubmit = async (data) => {
    try {
      if (currentProperty) {
        // Edit Mode
        const response = await api.put(`/api/properties/${currentProperty.id}`, data);
        setProperties(properties.map(p => p.id === currentProperty.id ? response.data : p));
        toast.success('Property updated successfully!');
      } else {
        // Create Mode
        const response = await api.post('/api/properties', data);
        setProperties([...properties, response.data]);
        toast.success('Property created successfully!');
      }
      handleClose();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to save property details.');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this property? This will delete all associated rooms.')) {
      try {
        await api.delete(`/api/properties/${id}`);
        setProperties(properties.filter(p => p.id !== id));
        toast.success('Property deleted successfully!');
      } catch (error) {
        toast.error('Failed to delete property.');
      }
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h4" sx={{ fontWeight: 'bold' }}>Properties Management</Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => handleOpen()} sx={{ borderRadius: 2 }}>
          Add Property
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
                <TableCell sx={{ fontWeight: 'bold' }}>Owner</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Contact Number</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Location</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Status</TableCell>
                <TableCell align="right" sx={{ fontWeight: 'bold' }}>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {properties.map((p) => (
                <TableRow key={p.id} hover>
                  <TableCell sx={{ fontWeight: 'medium' }}>{p.name}</TableCell>
                  <TableCell>{p.ownerName}</TableCell>
                  <TableCell>{p.contactNumber}</TableCell>
                  <TableCell>{p.location || 'N/A'}</TableCell>
                  <TableCell>
                    <Chip
                      label={p.status}
                      size="small"
                      color={p.status === 'ACTIVE' ? 'success' : p.status === 'MAINTENANCE' ? 'warning' : 'default'}
                      sx={{ fontWeight: 'bold', borderRadius: '6px' }}
                    />
                  </TableCell>
                  <TableCell align="right">
                    <IconButton color="primary" onClick={() => handleOpen(p)}><EditIcon /></IconButton>
                    <IconButton color="error" onClick={() => handleDelete(p.id)}><DeleteIcon /></IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {properties.length === 0 && (
                <TableRow>
                  <TableCell colSpan={6} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                    No properties registered yet.
                  </TableCell>
                </TableRow>
              )}
            </TableBody>
          </Table>
        </TableContainer>
      )}

      {/* Add / Edit Dialog */}
      <Dialog open={open} onClose={handleClose} maxWidth="sm" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>
          {currentProperty ? 'Edit Property Details' : 'Add New Property'}
        </DialogTitle>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogContent dividers>
            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Property Name"
                  error={!!errors.name}
                  helperText={errors.name?.message}
                  {...register('name', { required: 'Property name is required' })}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Owner Name"
                  error={!!errors.ownerName}
                  helperText={errors.ownerName?.message}
                  {...register('ownerName', { required: 'Owner name is required' })}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Contact Number"
                  error={!!errors.contactNumber}
                  helperText={errors.contactNumber?.message}
                  {...register('contactNumber', { required: 'Contact number is required' })}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Email"
                  error={!!errors.email}
                  helperText={errors.email?.message}
                  {...register('email', { email: 'Invalid email' })}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Address"
                  multiline
                  rows={2}
                  error={!!errors.address}
                  helperText={errors.address?.message}
                  {...register('address', { required: 'Address is required' })}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Location"
                  {...register('location')}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  select
                  margin="dense"
                  fullWidth
                  label="Status"
                  {...register('status')}
                >
                  <MenuItem value="ACTIVE">Active</MenuItem>
                  <MenuItem value="INACTIVE">Inactive</MenuItem>
                  <MenuItem value="MAINTENANCE">Maintenance</MenuItem>
                </TextField>
              </Grid>
              <Grid item xs={12}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Description"
                  multiline
                  rows={2}
                  {...register('description')}
                />
              </Grid>
            </Grid>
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

// Simple import Grid fix for MUI
import { Grid } from '@mui/material';

export default Properties;
