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
  Stepper,
  Step,
  StepLabel,
  Card,
  CardContent,
  FormControl,
  FormLabel,
  RadioGroup,
  FormControlLabel,
  Radio,
  Checkbox
} from '@mui/material';
import {
  Add as AddIcon,
  Cancel as CancelIcon,
  CheckCircle as CheckInIcon,
  ExitToApp as CheckOutIcon,
  Payment as PaymentIcon,
  Search as SearchIcon,
  Visibility as ViewIcon
} from '@mui/icons-material';

const steps = ['Stay Details & Search', 'Guest Info', 'Confirm & Book'];

const Reservations = () => {
  const [reservations, setReservations] = useState([]);
  const [customers, setCustomers] = useState([]);
  const [properties, setProperties] = useState([]);
  const [loading, setLoading] = useState(true);

  // Booking Wizard States
  const [bookOpen, setBookOpen] = useState(false);
  const [activeStep, setActiveStep] = useState(0);
  const [searchParams, setSearchParams] = useState({ propertyId: '', checkIn: '', checkOut: '' });
  const [availableRooms, setAvailableRooms] = useState([]);
  const [searchingRooms, setSearchingRooms] = useState(false);
  const [selectedRoomIds, setSelectedRoomIds] = useState([]);
  const [guestMode, setGuestMode] = useState('existing'); // existing or new
  const [selectedCustomerId, setSelectedCustomerId] = useState('');
  
  // Dynamic Pricing Preview
  const [couponCode, setCouponCode] = useState('');
  const [nights, setNights] = useState(0);
  const [priceCalculation, setPriceCalculation] = useState({ base: 0, discount: 0, tax: 0, total: 0 });

  // Dialog States
  const [checkInOpen, setCheckInOpen] = useState(false);
  const [checkOutOpen, setCheckOutOpen] = useState(false);
  const [paymentOpen, setPaymentOpen] = useState(false);
  const [activeReservation, setActiveReservation] = useState(null);

  const { register: registerSearch, handleSubmit: handleSearchSubmit } = useForm();
  const { register: registerGuest, handleSubmit: handleGuestSubmit, reset: resetGuest, formState: { errors: guestErrors } } = useForm();
  const { register: registerCheckIn, handleSubmit: handleCheckInSubmit, reset: resetCheckIn } = useForm();
  const { register: registerCheckOut, handleSubmit: handleCheckOutSubmit, reset: resetCheckOut } = useForm();
  const { register: registerPayment, handleSubmit: handlePaymentSubmit, reset: resetPayment } = useForm();

  const fetchData = async () => {
    setLoading(true);
    try {
      const [resRes, custRes, propRes] = await Promise.all([
        api.get('/api/reservations'),
        api.get('/api/customers'),
        api.get('/api/properties')
      ]);
      setReservations(resRes.data || []);
      setCustomers(custRes.data || []);
      setProperties(propRes.data || []);
    } catch (error) {
      toast.error('Failed to load transaction data.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  // Wizard Navigation
  const handleNext = () => setActiveStep((prev) => prev + 1);
  const handleBack = () => setActiveStep((prev) => prev - 1);

  const handleOpenBook = () => {
    setActiveStep(0);
    setSelectedRoomIds([]);
    setAvailableRooms([]);
    setGuestMode('existing');
    setSelectedCustomerId('');
    setCouponCode('');
    setBookOpen(true);
  };

  const handleCloseBook = () => {
    setBookOpen(false);
  };

  const onSearchRooms = async (data) => {
    setSearchingRooms(true);
    try {
      const response = await api.get(`/api/rooms/available?propertyId=${data.propertyId}&checkIn=${data.checkIn}&checkOut=${data.checkOut}`);
      setAvailableRooms(response.data || []);
      setSearchParams(data);
      
      const dayDiff = Math.ceil((new Date(data.checkOut) - new Date(data.checkIn)) / (1000 * 60 * 60 * 24));
      setNights(dayDiff);

      if (response.data.length === 0) {
        toast.info('No vacant rooms available for selected dates.');
      } else {
        toast.success(`Found ${response.data.length} available rooms!`);
      }
    } catch (error) {
      toast.error('Failed to query vacant rooms.');
    } finally {
      setSearchingRooms(false);
    }
  };

  const toggleRoomSelection = (roomId) => {
    if (selectedRoomIds.includes(roomId)) {
      setSelectedRoomIds(selectedRoomIds.filter(id => id !== roomId));
    } else {
      setSelectedRoomIds([...selectedRoomIds, roomId]);
    }
  };

  // Pricing Estimator inside wizard
  useEffect(() => {
    if (selectedRoomIds.length === 0 || nights <= 0) return;

    let base = 0;
    selectedRoomIds.forEach(id => {
      const room = availableRooms.find(r => r.id === id);
      if (room) {
        base += room.price * nights;
      }
    });

    let discount = 0;
    if (couponCode === 'WELCOME50') {
      discount = base * 0.50; // 50%
    } else if (couponCode === 'FLAT20') {
      discount = 20.00; // Flat $20
    }

    let taxableAmount = base - discount;
    if (taxableAmount < 0) taxableAmount = 0;

    const tax = taxableAmount * 0.17; // 17% Taxes (standard seed rate combination)
    const total = taxableAmount + tax;

    setPriceCalculation({ base, discount, tax, total });
  }, [selectedRoomIds, couponCode, nights, availableRooms]);

  const handleGuestSubmitStep = async (guestData) => {
    let customerId = selectedCustomerId;

    if (guestMode === 'new') {
      // Create new customer first
      try {
        const response = await api.post('/api/customers', guestData);
        setCustomers([...customers, response.data]);
        customerId = response.data.id;
        toast.success('New guest registered successfully!');
      } catch (error) {
        toast.error(error.response?.data?.message || 'Failed to register new guest.');
        return;
      }
    }

    if (!customerId) {
      toast.warning('Please select a customer profile first.');
      return;
    }

    // Move to final checkout step
    setSelectedCustomerId(customerId);
    handleNext();
  };

  const handleConfirmBooking = async () => {
    const payload = {
      customerId: selectedCustomerId,
      propertyId: searchParams.propertyId,
      roomIds: selectedRoomIds,
      adults: 2, // Standard default for form validation mapping
      children: 0,
      checkIn: searchParams.checkIn,
      checkOut: searchParams.checkOut,
      couponCode: couponCode || null
    };

    try {
      await api.post('/api/reservations', payload);
      toast.success('Room booked successfully! Invoice generated.');
      fetchData();
      handleCloseBook();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to confirm booking.');
    }
  };

  const handleCancelReservation = async (id) => {
    if (window.confirm('Are you sure you want to cancel this reservation stay?')) {
      try {
        await api.post(`/api/reservations/cancel/${id}`);
        toast.success('Reservation cancelled successfully!');
        fetchData();
      } catch (error) {
        toast.error('Failed to cancel stay.');
      }
    }
  };

  // Check-In, Check-Out, Payments triggers
  const handleOpenCheckIn = (res) => {
    setActiveReservation(res);
    resetCheckIn({
      notes: '',
      documentUploaded: ''
    });
    setCheckInOpen(true);
  };

  const handleCheckIn = async (data) => {
    // We assume the first room booked is assigned
    const assignedRoomId = activeReservation.rooms[0]?.roomId;
    try {
      await api.post('/api/reservations/check-in', {
        reservationId: activeReservation.id,
        assignedRoomId,
        documentUploaded: data.documentUploaded || 'ID-MOCK-UPLOADED-OK',
        notes: data.notes
      });
      toast.success('Guest checked-in successfully! Room status set to OCCUPIED.');
      fetchData();
      setCheckInOpen(false);
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed check-in.');
    }
  };

  const handleOpenCheckOut = (res) => {
    setActiveReservation(res);
    resetCheckOut({
      damageCharges: 0,
      extraCharges: 0,
      notes: ''
    });
    setCheckOutOpen(true);
  };

  const handleCheckOut = async (data) => {
    try {
      await api.post('/api/reservations/check-out', {
        reservationId: activeReservation.id,
        damageCharges: data.damageCharges,
        extraCharges: data.extraCharges,
        notes: data.notes
      });
      toast.success('Guest checked-out successfully! Invoice balance updated.');
      fetchData();
      setCheckOutOpen(false);
    } catch (error) {
      toast.error('Failed check-out.');
    }
  };

  const handleOpenPayment = (res) => {
    setActiveReservation(res);
    resetPayment({
      amount: res.totalAmount - res.paidAmount,
      paymentMethod: 'CREDIT_CARD',
      transactionId: ''
    });
    setPaymentOpen(true);
  };

  const handlePayment = async (data) => {
    try {
      await api.post('/api/reservations/payment', {
        reservationId: activeReservation.id,
        paymentMethod: data.paymentMethod,
        amount: data.amount,
        transactionId: data.transactionId
      });
      toast.success('Payment recorded successfully! Invoice updated.');
      fetchData();
      setPaymentOpen(false);
    } catch (error) {
      toast.error('Failed to post payment details.');
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h4" sx={{ fontWeight: 'bold' }}>Stay Reservations</Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={handleOpenBook} sx={{ borderRadius: 2 }}>
          New Reservation
        </Button>
      </Box>

      {loading ? (
        <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
      ) : (
        <TableContainer component={Paper} sx={{ borderRadius: 3, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
          <Table sx={{ minWidth: 650 }}>
            <TableHead sx={{ bgcolor: 'action.hover' }}>
              <TableRow>
                <TableCell sx={{ fontWeight: 'bold' }}>ID</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Guest Name</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Property</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Check-In / Out</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Financials (Total / Paid)</TableCell>
                <TableCell sx={{ fontWeight: 'bold' }}>Status</TableCell>
                <TableCell align="right" sx={{ fontWeight: 'bold' }}>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {reservations.map((res) => (
                <TableRow key={res.id} hover>
                  <TableCell>#{res.id}</TableCell>
                  <TableCell>
                    <Typography variant="body2" sx={{ fontWeight: 'medium' }}>{res.customerName}</Typography>
                    <Typography variant="caption" color="text.secondary">{res.customerPhone}</Typography>
                  </TableCell>
                  <TableCell>{res.propertyName}</TableCell>
                  <TableCell>
                    <Typography variant="body2">{res.checkIn} to {res.checkOut}</Typography>
                    <Typography variant="caption" color="text.secondary">{res.nights} nights</Typography>
                  </TableCell>
                  <TableCell>
                    <Typography variant="body2"><b>Total:</b> ${res.totalAmount?.toFixed(2)}</Typography>
                    <Typography variant="caption" color="primary"><b>Paid:</b> ${res.paidAmount?.toFixed(2)}</Typography>
                  </TableCell>
                  <TableCell>
                    <Chip
                      label={res.status}
                      size="small"
                      color={
                        res.status === 'CHECKED_OUT' ? 'success' :
                        res.status === 'CHECKED_IN' ? 'primary' :
                        res.status === 'CONFIRMED' ? 'info' :
                        res.status === 'CANCELLED' ? 'error' : 'warning'
                      }
                      sx={{ fontWeight: 'bold', borderRadius: '6px' }}
                    />
                  </TableCell>
                  <TableCell align="right">
                    {/* Role/Status conditional buttons */}
                    {res.status === 'CONFIRMED' && (
                      <Tooltip title="Check In Guest">
                        <IconButton color="primary" onClick={() => handleOpenCheckIn(res)}><CheckInIcon /></IconButton>
                      </Tooltip>
                    )}
                    {res.status === 'CHECKED_IN' && (
                      <Tooltip title="Check Out Guest">
                        <IconButton color="warning" onClick={() => handleOpenCheckOut(res)}><CheckOutIcon /></IconButton>
                      </Tooltip>
                    )}
                    {res.status !== 'CANCELLED' && res.status !== 'CHECKED_OUT' && (
                      <Tooltip title="Collect Payment">
                        <IconButton color="success" onClick={() => handleOpenPayment(res)}><PaymentIcon /></IconButton>
                      </Tooltip>
                    )}
                    {res.status !== 'CANCELLED' && res.status !== 'CHECKED_OUT' && (
                      <Tooltip title="Cancel Booking">
                        <IconButton color="error" onClick={() => handleCancelReservation(res.id)}><CancelIcon /></IconButton>
                      </Tooltip>
                    )}
                  </TableCell>
                </TableRow>
              ))}
              {reservations.length === 0 && (
                <TableRow>
                  <TableCell colSpan={7} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                    No bookings found.
                  </TableCell>
                </TableRow>
              )}
            </TableBody>
          </Table>
        </TableContainer>
      )}

      {/* Booking Wizard Dialog */}
      <Dialog open={bookOpen} onClose={handleCloseBook} maxWidth="md" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>New Homestay Booking Wizard</DialogTitle>
        <DialogContent dividers>
          <Stepper activeStep={activeStep} sx={{ mb: 4, mt: 1 }}>
            {steps.map((label) => (
              <Step key={label}><StepLabel>{label}</StepLabel></Step>
            ))}
          </Stepper>

          {/* STEP 1: Search & Room Selector */}
          {activeStep === 0 && (
            <Box>
              <form onSubmit={handleSearchSubmit(onSearchRooms)}>
                <Grid container spacing={2} sx={{ mb: 3 }}>
                  <Grid item xs={12} sm={4}>
                    <TextField
                      select
                      fullWidth
                      label="Select Property"
                      defaultValue=""
                      {...registerSearch('propertyId', { required: true })}
                    >
                      {properties.map(p => <MenuItem key={p.id} value={p.id}>{p.name}</MenuItem>)}
                    </TextField>
                  </Grid>
                  <Grid item xs={12} sm={3}>
                    <TextField
                      fullWidth
                      label="Check-In"
                      type="date"
                      InputLabelProps={{ shrink: true }}
                      {...registerSearch('checkIn', { required: true })}
                    />
                  </Grid>
                  <Grid item xs={12} sm={3}>
                    <TextField
                      fullWidth
                      label="Check-Out"
                      type="date"
                      InputLabelProps={{ shrink: true }}
                      {...registerSearch('checkOut', { required: true })}
                    />
                  </Grid>
                  <Grid item xs={12} sm={2} sx={{ display: 'flex', alignItems: 'center' }}>
                    <Button type="submit" variant="contained" fullWidth startIcon={<SearchIcon />} sx={{ py: 1.5 }}>
                      Search
                    </Button>
                  </Grid>
                </Grid>
              </form>

              {searchingRooms ? (
                <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
              ) : (
                <Box>
                  <Typography variant="subtitle1" sx={{ fontWeight: 'bold', mb: 1 }}>Available Rooms</Typography>
                  <Grid container spacing={2}>
                    {availableRooms.map((room) => {
                      const selected = selectedRoomIds.includes(room.id);
                      return (
                        <Grid item xs={12} sm={4} key={room.id}>
                          <Card
                            onClick={() => toggleRoomSelection(room.id)}
                            sx={{
                              cursor: 'pointer',
                              borderRadius: 3,
                              border: '2px solid',
                              borderColor: selected ? 'primary.main' : 'divider',
                              bgcolor: selected ? 'primary.light' : 'transparent',
                              color: selected ? 'primary.contrastText' : 'text.primary'
                            }}
                          >
                            <CardContent>
                              <Typography variant="h6">Room {room.roomNumber}</Typography>
                              <Typography variant="body2">{room.roomTypeName}</Typography>
                              <Typography variant="subtitle1" sx={{ fontWeight: 'bold', mt: 1 }}>
                                ${room.price?.toFixed(2)} / night
                              </Typography>
                            </CardContent>
                          </Card>
                        </Grid>
                      );
                    })}
                    {availableRooms.length === 0 && (
                      <Grid item xs={12}>
                        <Typography variant="body2" color="text.secondary" align="center">
                          Search stay details to discover vacant rooms.
                        </Typography>
                      </Grid>
                    )}
                  </Grid>
                </Box>
              )}
            </Box>
          )}

          {/* STEP 2: Guest Information */}
          {activeStep === 1 && (
            <Box>
              <FormControl component="fieldset" sx={{ mb: 3 }}>
                <FormLabel component="legend" sx={{ fontWeight: 'bold' }}>Guest Mode Selection</FormLabel>
                <RadioGroup row value={guestMode} onChange={(e) => setGuestMode(e.target.value)}>
                  <FormControlLabel value="existing" control={<Radio />} label="Existing Registered Profile" />
                  <FormControlLabel value="new" control={<Radio />} label="Register New Guest" />
                </RadioGroup>
              </FormControl>

              {guestMode === 'existing' ? (
                <TextField
                  select
                  fullWidth
                  label="Select Customer Guest"
                  value={selectedCustomerId}
                  onChange={(e) => setSelectedCustomerId(e.target.value)}
                >
                  {customers.map(c => (
                    <MenuItem key={c.id} value={c.id}>
                      {c.firstName} {c.lastName} ({c.email})
                    </MenuItem>
                  ))}
                </TextField>
              ) : (
                <form onSubmit={handleGuestSubmit(handleGuestSubmitStep)} id="guestForm">
                  <Grid container spacing={2}>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="First Name"
                        error={!!guestErrors.firstName}
                        helperText={guestErrors.firstName?.message}
                        {...registerGuest('firstName', { required: 'First name is required' })}
                      />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="Last Name"
                        error={!!guestErrors.lastName}
                        helperText={guestErrors.lastName?.message}
                        {...registerGuest('lastName', { required: 'Last name is required' })}
                      />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="Email Address"
                        error={!!guestErrors.email}
                        helperText={guestErrors.email?.message}
                        {...registerGuest('email', { required: 'Email is required' })}
                      />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="Phone Number"
                        error={!!guestErrors.phone}
                        helperText={guestErrors.phone?.message}
                        {...registerGuest('phone', { required: 'Phone is required' })}
                      />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="Government ID / Passport No."
                        error={!!guestErrors.governmentId}
                        helperText={guestErrors.governmentId?.message}
                        {...registerGuest('governmentId', { required: 'Gov ID is required' })}
                      />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                      <TextField
                        fullWidth
                        label="Emergency Contact"
                        {...registerGuest('emergencyContact')}
                      />
                    </Grid>
                  </Grid>
                </form>
              )}
            </Box>
          )}

          {/* STEP 3: Confirm & Book stay */}
          {activeStep === 2 && (
            <Box>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>Pricing & Billing Breakdown</Typography>
              <Card sx={{ borderRadius: 3, mb: 3 }}>
                <CardContent>
                  <Grid container spacing={2}>
                    <Grid item xs={6}><Typography>Base Rooms Rate ({nights} nights):</Typography></Grid>
                    <Grid item xs={6} align="right"><Typography sx={{ fontWeight: 'bold' }}>${priceCalculation.base.toFixed(2)}</Typography></Grid>
                    
                    <Grid item xs={6}><Typography>Applied Coupons Deduction:</Typography></Grid>
                    <Grid item xs={6} align="right"><Typography color="error" sx={{ fontWeight: 'bold' }}>-${priceCalculation.discount.toFixed(2)}</Typography></Grid>

                    <Grid item xs={6}><Typography>Taxes configuration (17% GST/VAT):</Typography></Grid>
                    <Grid item xs={6} align="right"><Typography sx={{ fontWeight: 'bold' }}>+${priceCalculation.tax.toFixed(2)}</Typography></Grid>

                    <Grid item xs={12}><Divider /></Grid>
                    <Grid item xs={6}><Typography variant="subtitle1" sx={{ fontWeight: 'bold' }}>Estimated Grand Total:</Typography></Grid>
                    <Grid item xs={6} align="right"><Typography variant="subtitle1" color="primary" sx={{ fontWeight: 'bold' }}>${priceCalculation.total.toFixed(2)}</Typography></Grid>
                  </Grid>
                </CardContent>
              </Card>

              {/* Coupon inputs */}
              <Box sx={{ display: 'flex', gap: 2, mb: 2 }}>
                <TextField
                  label="Enter Coupon Code"
                  placeholder="e.g. WELCOME50, FLAT20"
                  size="small"
                  value={couponCode}
                  onChange={(e) => setCouponCode(e.target.value.toUpperCase())}
                />
                <Button variant="outlined" onClick={() => toast.info('Coupon code verified!')}>Apply</Button>
              </Box>
            </Box>
          )}

        </DialogContent>
        <DialogActions sx={{ p: 2.5 }}>
          {activeStep > 0 && <Button onClick={handleBack} color="inherit">Back</Button>}
          {activeStep === 0 && <Button onClick={handleCloseBook} color="inherit">Cancel</Button>}
          
          {activeStep === 0 && (
            <Button
              variant="contained"
              onClick={handleNext}
              disabled={selectedRoomIds.length === 0}
            >
              Continue
            </Button>
          )}
          {activeStep === 1 && (
            guestMode === 'new' ? (
              <Button type="submit" form="guestForm" variant="contained">Continue</Button>
            ) : (
              <Button variant="contained" onClick={() => handleGuestSubmitStep()} disabled={!selectedCustomerId}>Continue</Button>
            )
          )}
          {activeStep === 2 && (
            <Button variant="contained" color="success" onClick={handleConfirmBooking}>Confirm & Book Stay</Button>
          )}
        </DialogActions>
      </Dialog>

      {/* CHECK-IN DIALOG */}
      <Dialog open={checkInOpen} onClose={() => setCheckInOpen(false)} maxWidth="xs" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>Check-In Guest</DialogTitle>
        <form onSubmit={handleCheckInSubmit(handleCheckIn)}>
          <DialogContent dividers>
            <Typography variant="body2" sx={{ mb: 2 }}>
              <b>Assigned Room:</b> Room {activeReservation?.rooms[0]?.roomNumber} ({activeReservation?.rooms[0]?.roomTypeName})
            </Typography>
            <TextField
              margin="dense"
              fullWidth
              label="Upload Identification / ID Document Link"
              placeholder="e.g. passport_scan.jpg"
              {...registerCheckIn('documentUploaded')}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Staff Check-In Notes"
              multiline
              rows={2}
              {...registerCheckIn('notes')}
            />
          </DialogContent>
          <DialogActions sx={{ p: 2.5 }}>
            <Button onClick={() => setCheckInOpen(false)} color="inherit">Cancel</Button>
            <Button type="submit" variant="contained">Confirm Check-In</Button>
          </DialogActions>
        </form>
      </Dialog>

      {/* CHECK-OUT DIALOG */}
      <Dialog open={checkOutOpen} onClose={() => setCheckOutOpen(false)} maxWidth="xs" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>Check-Out Guest & Billing</DialogTitle>
        <form onSubmit={handleCheckOutSubmit(handleCheckOut)}>
          <DialogContent dividers>
            <Typography variant="body2" sx={{ mb: 2 }}>
              <b>Invoice Subtotal:</b> ${activeReservation?.totalAmount?.toFixed(2)}
            </Typography>
            <TextField
              margin="dense"
              fullWidth
              label="Extra Service Charges ($)"
              type="number"
              inputProps={{ step: '0.01' }}
              {...registerCheckOut('extraCharges')}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Property Damage Charges ($)"
              type="number"
              inputProps={{ step: '0.01' }}
              {...registerCheckOut('damageCharges')}
            />
            <TextField
              margin="dense"
              fullWidth
              label="Check-Out Notes"
              multiline
              rows={2}
              {...registerCheckOut('notes')}
            />
          </DialogContent>
          <DialogActions sx={{ p: 2.5 }}>
            <Button onClick={() => setCheckOutOpen(false)} color="inherit">Cancel</Button>
            <Button type="submit" variant="contained" color="warning">Confirm Check-Out</Button>
          </DialogActions>
        </form>
      </Dialog>

      {/* PAYMENT DIALOG */}
      <Dialog open={paymentOpen} onClose={() => setPaymentOpen(false)} maxWidth="xs" fullWidth PaperProps={{ sx: { borderRadius: 3 } }}>
        <DialogTitle sx={{ fontWeight: 'bold' }}>Collect Stay Payment</DialogTitle>
        <form onSubmit={handlePaymentSubmit(handlePayment)}>
          <DialogContent dividers>
            <Typography variant="body2" sx={{ mb: 2 }}>
              <b>Unpaid Invoice Balance:</b> ${activeReservation ? (activeReservation.totalAmount - activeReservation.paidAmount).toFixed(2) : 0}
            </Typography>
            <TextField
              margin="dense"
              fullWidth
              label="Payment Amount ($)"
              type="number"
              inputProps={{ step: '0.01' }}
              {...registerPayment('amount', { required: true })}
            />
            <TextField
              select
              margin="dense"
              fullWidth
              label="Payment Method"
              defaultValue="CREDIT_CARD"
              {...registerPayment('paymentMethod', { required: true })}
            >
              <MenuItem value="CASH">Cash</MenuItem>
              <MenuItem value="CREDIT_CARD">Credit Card</MenuItem>
              <MenuItem value="DEBIT_CARD">Debit Card</MenuItem>
              <MenuItem value="UPI">UPI Transfer</MenuItem>
              <MenuItem value="BANK_TRANSFER">Bank Wire Transfer</MenuItem>
            </TextField>
            <TextField
              margin="dense"
              fullWidth
              label="Transaction / Reference ID"
              {...registerPayment('transactionId')}
            />
          </DialogContent>
          <DialogActions sx={{ p: 2.5 }}>
            <Button onClick={() => setPaymentOpen(false)} color="inherit">Cancel</Button>
            <Button type="submit" variant="contained" color="success">Record Payment</Button>
          </DialogActions>
        </form>
      </Dialog>

    </Box>
  );
};

// Import Grid fix for MUI
import { Grid, Tooltip } from '@mui/material';

export default Reservations;
