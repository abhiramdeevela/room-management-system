import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { toast } from 'react-toastify';
import { useForm } from 'react-hook-form';
import {
  Box,
  Typography,
  Button,
  Grid,
  Card,
  CardContent,
  TextField,
  Divider,
  CircularProgress
} from '@mui/material';
import { Save as SaveIcon } from '@mui/icons-material';

const Settings = () => {
  const [loading, setLoading] = useState(true);
  const { register, handleSubmit, reset } = useForm();

  const fetchSettings = async () => {
    setLoading(true);
    try {
      const response = await api.get('/api/settings');
      reset(response.data || {});
    } catch (error) {
      toast.error('Failed to load application settings.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchSettings();
  }, []);

  const onSubmit = async (data) => {
    try {
      await api.post('/api/settings', data);
      toast.success('System settings saved successfully!');
    } catch (error) {
      toast.error('Failed to update system parameters.');
    }
  };

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
    );
  }

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>Application Settings</Typography>

      <form onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={3}>
          
          {/* Company Metadata */}
          <Grid item xs={12} md={6}>
            <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
              <CardContent sx={{ p: 3 }}>
                <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>Company Details</Typography>
                
                <TextField
                  margin="dense"
                  fullWidth
                  label="Company Name"
                  {...register('company_name')}
                />
                <TextField
                  margin="dense"
                  fullWidth
                  label="Contact Email"
                  {...register('company_email')}
                />
                <TextField
                  margin="dense"
                  fullWidth
                  label="Contact Phone"
                  {...register('company_phone')}
                />
                <TextField
                  margin="dense"
                  fullWidth
                  label="Business Address"
                  multiline
                  rows={2}
                  {...register('company_address')}
                />
              </CardContent>
            </Card>
          </Grid>

          {/* Booking rules */}
          <Grid item xs={12} md={6}>
            <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
              <CardContent sx={{ p: 3 }}>
                <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>Stay & Scheduling Rules</Typography>
                
                <Grid container spacing={2}>
                  <Grid item xs={6}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="Standard Check-In Time"
                      placeholder="e.g. 14:00"
                      {...register('check_in_time')}
                    />
                  </Grid>
                  <Grid item xs={6}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="Standard Check-Out Time"
                      placeholder="e.g. 11:00"
                      {...register('check_out_time')}
                    />
                  </Grid>
                </Grid>
                
                <TextField
                  margin="dense"
                  fullWidth
                  label="Currency Symbol"
                  placeholder="e.g. $, ₹, €"
                  {...register('currency_symbol')}
                />
                <TextField
                  margin="dense"
                  fullWidth
                  label="Cancellation Policy Description"
                  multiline
                  rows={2}
                  {...register('cancellation_policy')}
                />
              </CardContent>
            </Card>
          </Grid>

          {/* Email Host configs */}
          <Grid item xs={12}>
            <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
              <CardContent sx={{ p: 3 }}>
                <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>Transactional Email Server (SMTP)</Typography>
                <Grid container spacing={2}>
                  <Grid item xs={12} sm={4}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="SMTP Server Host"
                      {...register('email_host')}
                    />
                  </Grid>
                  <Grid item xs={12} sm={2}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="SMTP Port"
                      {...register('email_port')}
                    />
                  </Grid>
                  <Grid item xs={12} sm={3}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="Username Account"
                      {...register('email_username')}
                    />
                  </Grid>
                  <Grid item xs={12} sm={3}>
                    <TextField
                      margin="dense"
                      fullWidth
                      label="Password / App Credentials"
                      type="password"
                      {...register('email_password')}
                    />
                  </Grid>
                </Grid>
              </CardContent>
            </Card>
          </Grid>

          <Grid item xs={12} sx={{ display: 'flex', justifyContent: 'flex-end' }}>
            <Button type="submit" variant="contained" startIcon={<SaveIcon />} sx={{ px: 4, py: 1.2, borderRadius: 2 }}>
              Save Settings
            </Button>
          </Grid>

        </Grid>
      </form>
    </Box>
  );
};

export default Settings;
