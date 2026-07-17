import React from 'react';
 import { useNavigate, useLocation, Link } from 'react-router-dom';
import { useForm } from 'react-hook-form';
import api from '../services/api';
import { toast } from 'react-toastify';
import {
  Box,
  Card,
  CardContent,
  Typography,
  TextField,
  Button,
  CircularProgress,
  Container,
  InputAdornment
} from '@mui/material';
import {
  LockOutlined as LockIcon,
  EmailOutlined as EmailIcon,
  KeyOutlined as CodeIcon
} from '@mui/icons-material';

const ResetPassword = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const [submitting, setSubmitting] = React.useState(false);

  // Extract email from query parameter if present
  const queryParams = new URLSearchParams(location.search);
  const emailParam = queryParams.get('email') || '';

  const {
    register,
    handleSubmit,
    formState: { errors }
  } = useForm({
    defaultValues: {
      email: emailParam,
      token: ''
    }
  });

  const onSubmit = async (data) => {
    setSubmitting(true);
    try {
      await api.post('/api/auth/reset-password', data);
      toast.success('Password reset successfully! Please sign in with your new credentials.');
      navigate('/login');
    } catch (error) {
      const message = error.response?.data?.message || 'Failed to reset password. Please check your inputs.';
      toast.error(message);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <Box
      sx={{
        minHeight: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        background: 'linear-gradient(135deg, #4f46e5 0%, #ec4899 100%)',
        py: 4,
      }}
    >
      <Container maxWidth="xs">
        <Card sx={{ borderRadius: 4, boxShadow: '0px 10px 30px rgba(0,0,0,0.2)', backdropFilter: 'blur(20px)', bgcolor: 'background.paper' }}>
          <CardContent sx={{ p: 4 }}>
            <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', mb: 3 }}>
              <Box sx={{ p: 1.5, borderRadius: '50%', bgcolor: 'success.main', color: 'primary.contrastText', mb: 1 }}>
                <LockIcon fontSize="medium" />
              </Box>
              <Typography variant="h5" component="h1" sx={{ fontWeight: 'bold' }}>
                Reset Password
              </Typography>
              <Typography variant="body2" color="text.secondary" align="center">
                Enter your reset code and choose a new password.
              </Typography>
            </Box>

            <form onSubmit={handleSubmit(onSubmit)}>
              <TextField
                margin="dense"
                fullWidth
                id="email"
                label="Email Address"
                error={!!errors.email}
                helperText={errors.email?.message}
                {...register('email', {
                  required: 'Email is required',
                  pattern: { value: /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,4}$/, message: 'Invalid email address' }
                })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <EmailIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

              <TextField
                margin="dense"
                fullWidth
                id="token"
                label="Reset Code (6 characters)"
                error={!!errors.token}
                helperText={errors.token?.message}
                {...register('token', { required: 'Reset code is required' })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <CodeIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

              <TextField
                margin="dense"
                fullWidth
                name="newPassword"
                label="New Password"
                type="password"
                id="newPassword"
                error={!!errors.newPassword}
                helperText={errors.newPassword?.message}
                {...register('newPassword', { required: 'New password is required', minLength: { value: 6, message: 'Minimum 6 characters' } })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <LockIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

              <Button
                type="submit"
                fullWidth
                variant="contained"
                disabled={submitting}
                sx={{
                  mt: 3,
                  py: 1.2,
                  borderRadius: 2,
                  fontWeight: 'bold',
                  boxShadow: '0 4px 14px 0 rgba(79, 70, 229, 0.4)',
                }}
              >
                {submitting ? <CircularProgress size={24} color="inherit" /> : 'Reset Password'}
              </Button>
            </form>

            <Box sx={{ mt: 3, textAlign: 'center' }}>
              <Typography variant="body2" color="text.secondary">
                Remember your credentials?{' '}
                <Link to="/login" style={{ textDecoration: 'none', color: '#4f46e5', fontWeight: 'bold' }}>
                  Sign In
                </Link>
              </Typography>
            </Box>
          </CardContent>
        </Card>
      </Container>
    </Box>
  );
};

export default ResetPassword;
