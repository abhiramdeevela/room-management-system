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
  Chip,
  FormControl,
  FormLabel,
  FormGroup,
  FormControlLabel,
  Checkbox
} from '@mui/material';
import {
  Add as AddIcon,
  Edit as EditIcon,
  Delete as DeleteIcon
} from '@mui/icons-material';

const Rooms = () => {
  const [rooms, setRooms] = useState([]);
  const [properties, setProperties] = useState([]);
  const [roomTypes, setRoomTypes] = useState([]);
  const [amenities, setAmenities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [open, setOpen] = useState(false);
  const [currentRoom, setCurrentRoom] = useState(null);
  
  const [selectedAmenities, setSelectedAmenities] = useState([]);

  const { register, handleSubmit, reset, setValue, formState: { errors } } = useForm();

  const fetchInitialData = async () => {
    setLoading(true);
    try {
      const [roomsRes, propRes, typesRes, amenRes] = await Promise.all([
        api.get('/api/rooms'),
        api.get('/api/properties'),
        api.get('/api/room-types'),
        api.get('/api/amenities')
      ]);
      setRooms(roomsRes.data || []);
      setProperties(propRes.data || []);
      setRoomTypes(typesRes.data || []);
      setAmenities(amenRes.data || []);
    } catch (error) {
      toast.error('Failed to load rooms master data.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchInitialData();
  }, []);

  const handleOpen = (room = null) => {
    setCurrentRoom(room);
    setSelectedAmenities(room ? Array.from(room.amenityIds || []) : []);
    reset({
      roomNumber: room?.roomNumber || '',
      propertyId: room?.propertyId || '',
      roomTypeId: room?.roomTypeId || '',
      floor: room?.floor || '',
      capacity: room?.capacity || '',
      price: room?.price || '',
      status: room?.status || 'AVAILABLE',
      images: room?.images || ''
    });
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setCurrentRoom(null);
    setSelectedAmenities([]);
  };

  const handleAmenityChange = (id) => {
    if (selectedAmenities.includes(id)) {
      setSelectedAmenities(selectedAmenities.filter(item => item !== id));
    } else {
      setSelectedAmenities([...selectedAmenities, id]);
    }
  };

  const onSubmit = async (data) => {
    // Add amenities
    const payload = {
      ...data,
      amenityIds: selectedAmenities
    };

    try {
      if (currentRoom) {
        const response = await api.put(`/api/rooms/${currentRoom.id}`, payload);
        // Refresh full rooms because of relationship name maps
        const roomsRes = await api.get('/api/rooms');
        setRooms(roomsRes.data || []);
        toast.success('Room updated successfully!');
      } else {
        await api.post('/api/rooms', payload);
        const roomsRes = await api.get('/api/rooms');
        setRooms(roomsRes.data || []);
        toast.success('Room created successfully!');
      }
      handleClose();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to save room details.');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this room? This will cancel active bookings.')) {
      try {
        await api.delete(`/api/rooms/${id}`);
        setRooms(rooms.filter(r => r.id !== id));
        toast.success('Room deleted successfully!');
      } catch (error) {
        toast.error('Failed to delete room.');
      }
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h4" sx={{ fontWeight: 'bold' }}>Room Management</Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => handleOpen()} sx={{ borderRadius: 2 }}>
          Add Room
        </Button>
      </Box>

      {loading ? (
        <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
      ) : (
        <TableContainer component={Paper} sx={{ borderRadius: 3, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
          <Table sx={{ minWidth: 650 }}>
            <TableHead sx={{ bgcolor: 'action.hover' }}>
              <TableRow>
                <TableCell sx={{ fontWeight: 'bold' }}>Room No.</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Property</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Room Type</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Floor</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Capacity</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Nightly Price</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Status</TableCell>
                <TableCell align="right" sx={{ fontWeight: 'bold' }}>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rooms.map((r) => (
                <TableRow key={r.id} hover>
                  <TableCell sx={{ fontWeight: 'medium' }}>Room {r.roomNumber}</TableCell>
                  <TableCell>{r.propertyName}</TableCell>
                  <TableCell>{r.roomTypeName}</TableCell>
                  <TableCell>Floor {r.floor}</TableCell>
                  <TableCell>{r.capacity} guests</TableCell>
                  <TableCell>${r.price?.toFixed(2)}</TableCell>
                  <TableCell>
                    <Chip
                      label={r.status}
                      size="small"
                      color={
                        r.status === 'AVAILABLE' ? 'success' :
                        r.status === 'OCCUPIED' ? 'error' :
                        r.status === 'RESERVED' ? 'info' :
                        r.status === 'CLEANING' ? 'warning' : 'default'
                      }
                      sx={{ fontWeight: 'bold', borderRadius: '6px' }}
                    />
                  </TableCell>
                  <TableCell align="right">
                    <IconButton color="primary" onClick={() => handleOpen(r)}><EditIcon /></IconButton>
                    <IconButton color="error" onClick={() => handleDelete(r.id)}><DeleteIcon /></IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {rooms.length === 0 && (
                <TableRow>
                  <TableCell colSpan={8} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                    No rooms registered yet.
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
          {currentRoom ? 'Edit Room Settings' : 'Add New Room'}
        </DialogTitle>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogContent dividers>
            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Room Number"
                  placeholder="e.g. 101, 204B"
                  error={!!errors.roomNumber}
                  helperText={errors.roomNumber?.message}
                  {...register('roomNumber', { required: 'Room number is required' })}
                />
              </Grid>
              
              <Grid item xs={12} sm={6}>
                <TextField
                  select
                  margin="dense"
                  fullWidth
                  label="Property"
                  defaultValue=""
                  error={!!errors.propertyId}
                  helperText={errors.propertyId?.message}
                  {...register('propertyId', { required: 'Property association is required' })}
                >
                  {properties.map((p) => (
                    <MenuItem key={p.id} value={p.id}>{p.name}</MenuItem>
                  ))}
                </TextField>
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  select
                  margin="dense"
                  fullWidth
                  label="Room Type"
                  defaultValue=""
                  error={!!errors.roomTypeId}
                  helperText={errors.roomTypeId?.message}
                  {...register('roomTypeId', { required: 'Room type selection is required' })}
                >
                  {roomTypes.map((rt) => (
                    <MenuItem key={rt.id} value={rt.id}>{rt.name}</MenuItem>
                  ))}
                </TextField>
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Floor"
                  type="number"
                  error={!!errors.floor}
                  helperText={errors.floor?.message}
                  {...register('floor', { required: 'Floor is required' })}
                />
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Capacity (Guests)"
                  type="number"
                  error={!!errors.capacity}
                  helperText={errors.capacity?.message}
                  {...register('capacity', { required: 'Capacity is required' })}
                />
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Nightly Price"
                  type="number"
                  inputProps={{ step: '0.01' }}
                  error={!!errors.price}
                  helperText={errors.price?.message}
                  {...register('price', { required: 'Nightly price is required', min: { value: 0, message: 'Price cannot be negative' } })}
                />
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  select
                  margin="dense"
                  fullWidth
                  label="Room Status"
                  {...register('status')}
                >
                  <MenuItem value="AVAILABLE">Available</MenuItem>
                  <MenuItem value="RESERVED">Reserved</MenuItem>
                  <MenuItem value="OCCUPIED">Occupied</MenuItem>
                  <MenuItem value="CLEANING">Cleaning</MenuItem>
                  <MenuItem value="MAINTENANCE">Maintenance</MenuItem>
                </TextField>
              </Grid>

              <Grid item xs={12} sm={6}>
                <TextField
                  margin="dense"
                  fullWidth
                  label="Image URL"
                  {...register('images')}
                />
              </Grid>

              {/* Amenities checklist */}
              <Grid item xs={12}>
                <FormControl component="fieldset" variant="standard" sx={{ mt: 1 }}>
                  <FormLabel component="legend" sx={{ fontWeight: 'bold' }}>Room Amenities</FormLabel>
                  <FormGroup sx={{ display: 'flex', flexDirection: 'row', flexWrap: 'wrap', gap: 1 }}>
                    {amenities.map((amenity) => (
                      <FormControlLabel
                        key={amenity.id}
                        control={
                          <Checkbox
                            checked={selectedAmenities.includes(amenity.id)}
                            onChange={() => handleAmenityChange(amenity.id)}
                          />
                        }
                        label={amenity.name}
                      />
                    ))}
                  </FormGroup>
                </FormControl>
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

// Import Grid fix for MUI
import { Grid } from '@mui/material';

export default Rooms;
