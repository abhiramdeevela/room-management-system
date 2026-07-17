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
  MenuItem,
  InputAdornment
} from '@mui/material';
import {
  LockOutlined as LockIcon,
  EmailOutlined as EmailIcon,
  PhoneOutlined as PhoneIcon,
  AssignmentIndOutlined as RoleIcon,
  PersonOutlined as UserIcon
} from '@mui/icons-material';

const Register = () => {
  const navigate = useNavigate();
  const [submitting, setSubmitting] = React.useState(false);

  const {
    register,
    handleSubmit,
    formState: { errors }
  } = useForm({
    defaultValues: {
      role: 'ROLE_CUSTOMER'
    }
  });

  const onSubmit = async (data) => {
    setSubmitting(true);
    try {
      await api.post('/api/auth/register', data);
      toast.success('Registration successful! Please login.');
      navigate('/login');
    } catch (error) {
      const message = error.response?.data?.message || 'Registration failed. Please check inputs.';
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
              <Box sx={{ p: 1.5, borderRadius: '50%', bgcolor: 'secondary.main', color: 'primary.contrastText', mb: 1 }}>
                <UserIcon fontSize="medium" />
              </Box>
              <Typography variant="h5" component="h1" sx={{ fontWeight: 'bold' }}>
                CozyStays Sign Up
              </Typography>
              <Typography variant="body2" color="text.secondary">
                Create a CozyStays Portal account
              </Typography>
            </Box>

            <form onSubmit={handleSubmit(onSubmit)}>
              <TextField
                margin="dense"
                fullWidth
                id="username"
                label="Username"
                error={!!errors.username}
                helperText={errors.username?.message}
                {...register('username', { required: 'Username is required', minLength: { value: 3, message: 'Minimum 3 characters' } })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <UserIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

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
                id="phone"
                label="Phone Number"
                error={!!errors.phone}
                helperText={errors.phone?.message}
                {...register('phone')}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <PhoneIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

              <TextField
                margin="dense"
                fullWidth
                name="password"
                label="Password"
                type="password"
                id="password"
                error={!!errors.password}
                helperText={errors.password?.message}
                {...register('password', { required: 'Password is required', minLength: { value: 6, message: 'Minimum 6 characters' } })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <LockIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              />

              <TextField
                select
                margin="dense"
                fullWidth
                name="role"
                label="Select Role Profile"
                id="role"
                error={!!errors.role}
                helperText={errors.role?.message}
                {...register('role', { required: 'Role is required' })}
                InputProps={{
                  startAdornment: (
                    <InputAdornment position="start">
                      <RoleIcon color="action" />
                    </InputAdornment>
                  ),
                }}
              >
                <MenuItem value="ROLE_CUSTOMER">Customer</MenuItem>
                <MenuItem value="ROLE_RECEPTIONIST">Receptionist</MenuItem>
                <MenuItem value="ROLE_MANAGER">Manager</MenuItem>
                <MenuItem value="ROLE_ADMIN">Administrator</MenuItem>
              </TextField>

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
                {submitting ? <CircularProgress size={24} color="inherit" /> : 'Create Account'}
              </Button>
            </form>

            <Box sx={{ mt: 3, textAlign: 'center' }}>
              <Typography variant="body2" color="text.secondary">
                Already have an account?{' '}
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

export default Register;
