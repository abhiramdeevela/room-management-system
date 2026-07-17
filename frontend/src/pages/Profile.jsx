import React from 'react';
import { useSelector } from 'react-redux';
import { useForm } from 'react-hook-form';
import api from '../services/api';
import { toast } from 'react-toastify';
import {
  Box,
  Typography,
  Grid,
  Card,
  CardContent,
  TextField,
  Button,
  Avatar,
  Divider
} from '@mui/material';
import {
  Save as SaveIcon,
  Lock as LockIcon,
  Person as PersonIcon
} from '@mui/icons-material';

const Profile = () => {
  const { user } = useSelector((state) => state.auth);

  const { register: registerProfile, handleSubmit: handleProfileSubmit } = useForm({
    defaultValues: {
      email: user?.email || '',
      phone: user?.phone || ''
    }
  });

  const { register: registerPassword, handleSubmit: handlePasswordSubmit, reset: resetPassword, formState: { errors } } = useForm();

  const onUpdateProfile = async (data) => {
    try {
      // In a real app, calls profile update endpoint
      await api.post(`/api/settings`, {
        // mock metadata settings mapping or profile update
      });
      toast.success('Profile details updated successfully (simulation)!');
    } catch (error) {
      toast.error('Failed to update details.');
    }
  };

  const onChangePassword = async (data) => {
    if (data.newPassword !== data.confirmPassword) {
      toast.error('New passwords do not match!');
      return;
    }
    try {
      // Calls forgot-password/reset-password flow or change password endpoint
      await api.post('/api/auth/reset-password', {
        email: user.email,
        token: 'MOCK-TOKEN-OK', // Mock token mapping
        newPassword: data.newPassword
      });
      toast.success('Password changed successfully!');
      resetPassword();
    } catch (error) {
      toast.error('Failed to reset password. Verify email credentials.');
    }
  };

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>User Profile</Typography>

      <Grid container spacing={3}>
        
        {/* User Card */}
        <Grid item xs={12} md={4}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none', textAlign: 'center', py: 4 }}>
            <CardContent sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
              <Avatar sx={{ width: 100, height: 100, bgcolor: 'primary.main', fontSize: 40, mb: 2 }}>
                {user ? user.username.charAt(0).toUpperCase() : 'U'}
              </Avatar>
              <Typography variant="h5" sx={{ fontWeight: 'bold' }}>{user?.username}</Typography>
              <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>{user?.email}</Typography>
              <Chip
                label={user?.role?.replace('ROLE_', '')}
                color="primary"
                sx={{ fontWeight: 'bold', borderRadius: '8px' }}
              />
            </CardContent>
          </Card>
        </Grid>

        {/* Edit Info Form */}
        <Grid item xs={12} md={8}>
          <Grid container spacing={3}>
            
            {/* Account Information */}
            <Grid item xs={12}>
              <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
                <CardContent sx={{ p: 3 }}>
                  <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2, display: 'flex', alignItems: 'center', gap: 1 }}>
                    <PersonIcon /> Personal Information
                  </Typography>
                  <form onSubmit={handleProfileSubmit(onUpdateProfile)}>
                    <Grid container spacing={2}>
                      <Grid item xs={12} sm={6}>
                        <TextField
                          fullWidth
                          label="Username Account"
                          disabled
                          value={user?.username || ''}
                        />
                      </Grid>
                      <Grid item xs={12} sm={6}>
                        <TextField
                          fullWidth
                          label="Email Address"
                          {...registerProfile('email')}
                        />
                      </Grid>
                      <Grid item xs={12} sm={6}>
                        <TextField
                          fullWidth
                          label="Contact Phone"
                          {...registerProfile('phone')}
                        />
                      </Grid>
                      <Grid item xs={12} sx={{ display: 'flex', justifyContent: 'flex-end' }}>
                        <Button type="submit" variant="contained" startIcon={<SaveIcon />}>
                          Save Changes
                        </Button>
                      </Grid>
                    </Grid>
                  </form>
                </CardContent>
              </Card>
            </Grid>

            {/* Change Password Form */}
            <Grid item xs={12}>
              <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
                <CardContent sx={{ p: 3 }}>
                  <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2, display: 'flex', alignItems: 'center', gap: 1 }}>
                    <LockIcon /> Security Controls
                  </Typography>
                  <form onSubmit={handlePasswordSubmit(onChangePassword)}>
                    <Grid container spacing={2}>
                      <Grid item xs={12} sm={6}>
                        <TextField
                          fullWidth
                          label="New Password"
                          type="password"
                          error={!!errors.newPassword}
                          helperText={errors.newPassword?.message}
                          {...registerPassword('newPassword', { required: 'New password is required', minLength: { value: 6, message: 'Minimum 6 characters' } })}
                        />
                      </Grid>
                      <Grid item xs={12} sm={6}>
                        <TextField
                          fullWidth
                          label="Confirm New Password"
                          type="password"
                          error={!!errors.confirmPassword}
                          helperText={errors.confirmPassword?.message}
                          {...registerPassword('confirmPassword', { required: 'Please confirm password' })}
                        />
                      </Grid>
                      <Grid item xs={12} sx={{ display: 'flex', justifyContent: 'flex-end' }}>
                        <Button type="submit" variant="contained" color="warning" startIcon={<LockIcon />}>
                          Change Password
                        </Button>
                      </Grid>
                    </Grid>
                  </form>
                </CardContent>
              </Card>
            </Grid>

          </Grid>
        </Grid>

      </Grid>
    </Box>
  );
};

import { Chip } from '@mui/material';

export default Profile;
