import React, { useState } from 'react';
import { Box, Card, CardContent, TextField, Button, Typography, Alert, Grid } from '@mui/material';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../hooks/useAuth';
import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';

const RegisterPage = () => {
  const [formData, setFormData] = useState({
    username: '', password: '', fullName: '', email: '', phone: '', role: 'CUSTOMER'
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();
  const { register } = useAuth();

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleRegister = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    
    try {
      await register(formData);
      navigate('/');
    } catch (err) {
      setError(err.response?.data?.message || 'Registration failed. Try a different username/email.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Box sx={{ minHeight: '100vh', display: 'flex', alignItems: 'center', justifyContent: 'center', py: 4 }} className="gradient-bg">
      <Card sx={{ maxWidth: 600, width: '90%', p: 2, borderRadius: 3, boxShadow: '0 8px 32px rgba(0,0,0,0.2)' }}>
        <CardContent>
          <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', mb: 3 }}>
            <Box sx={{ p: 1.5, backgroundColor: '#eee', borderRadius: '50%', mb: 2 }}>
              <DirectionsCarIcon color="primary" fontSize="large" />
            </Box>
            <Typography variant="h5" component="h1" fontWeight="bold">
              Create an Account
            </Typography>
            <Typography variant="body2" color="text.secondary">
              Join the Vehicle Service Center to book appointments
            </Typography>
          </Box>

          {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

          <form onSubmit={handleRegister}>
            <Grid container spacing={2}>
              <Grid item xs={12}>
                <TextField label="Full Name" name="fullName" variant="outlined" fullWidth value={formData.fullName} onChange={handleChange} required />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField label="Username" name="username" variant="outlined" fullWidth value={formData.username} onChange={handleChange} required />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField label="Password" name="password" type="password" variant="outlined" fullWidth value={formData.password} onChange={handleChange} required />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField label="Email" name="email" type="email" variant="outlined" fullWidth value={formData.email} onChange={handleChange} required />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField label="Phone" name="phone" variant="outlined" fullWidth value={formData.phone} onChange={handleChange} />
              </Grid>
            </Grid>
            <Button
              type="submit"
              variant="contained"
              color="primary"
              fullWidth
              size="large"
              sx={{ mt: 3, mb: 2, py: 1.5 }}
              disabled={loading}
            >
              {loading ? 'Registering...' : 'Register'}
            </Button>
          </form>

          <Box textAlign="center">
            <Typography variant="body2">
              Already have an account? <Link to="/login" style={{ color: '#7c4dff', textDecoration: 'none', fontWeight: 'bold' }}>Sign In</Link>
            </Typography>
          </Box>
        </CardContent>
      </Card>
    </Box>
  );
};

export default RegisterPage;
