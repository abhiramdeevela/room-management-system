import React from 'react';
import { useNavigate, Link } from 'react-router-dom';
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
  EmailOutlined as EmailIcon,
  HelpOutlined as HelpIcon
} from '@mui/icons-material';

const ForgotPassword = () => {
  const navigate = useNavigate();
  const [submitting, setSubmitting] = React.useState(false);

  const {
    register,
    handleSubmit,
    formState: { errors }
  } = useForm();

  const onSubmit = async (data) => {
    setSubmitting(true);
    try {
      const response = await api.post('/api/auth/forgot-password', data);
      toast.success(response.data.message || 'Reset code sent to email.');
      // Direct user to reset password page, pre-populating email
      navigate(`/reset-password?email=${encodeURIComponent(data.email)}`);
    } catch (error) {
      const message = error.response?.data?.message || 'Error occurred. Please try again.';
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
              <Box sx={{ p: 1.5, borderRadius: '50%', bgcolor: 'warning.main', color: 'primary.contrastText', mb: 1 }}>
                <HelpIcon fontSize="medium" />
              </Box>
              <Typography variant="h5" component="h1" sx={{ fontWeight: 'bold' }}>
                Forgot Password
              </Typography>
              <Typography variant="body2" color="text.secondary" align="center">
                Enter your email address and we'll send you a recovery code to reset your password.
              </Typography>
            </Box>

            <form onSubmit={handleSubmit(onSubmit)}>
              <TextField
                margin="normal"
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
                {submitting ? <CircularProgress size={24} color="inherit" /> : 'Send Reset Code'}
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

export default ForgotPassword;
