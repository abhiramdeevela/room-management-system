import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { toast } from 'react-toastify';
import {
  Grid,
  Card,
  CardContent,
  Typography,
  Box,
  CircularProgress,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  Chip,
  Button
} from '@mui/material';
import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer,
  AreaChart,
  Area,
  PieChart,
  Pie,
  Cell,
  LineChart,
  Line
} from 'recharts';
import {
  HomeWork as PropertyIcon,
  MeetingRoom as RoomIcon,
  AttachMoney as MoneyIcon,
  Group as GuestIcon,
  CheckCircleOutlined as CheckInIcon,
  ExitToApp as CheckOutIcon,
  TrendingUp as RevenueIcon,
  HourglassEmpty as PendingIcon
} from '@mui/icons-material';

const COLORS = ['#6366f1', '#ec4899', '#f59e0b', '#10b981', '#a855f7'];

const Dashboard = () => {
  const [stats, setStats] = useState(null);
  const [charts, setCharts] = useState(null);
  const [recent, setRecent] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchDashboardData = async () => {
      try {
        const [statsRes, chartsRes, recentRes] = await Promise.all([
          api.get('/api/dashboard/stats'),
          api.get('/api/dashboard/charts'),
          api.get('/api/reservations')
        ]);
        setStats(statsRes.data);
        setCharts(chartsRes.data);
        // Sort and get top 5 recent reservations
        const sorted = (recentRes.data || []).sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt)).slice(0, 5);
        setRecent(sorted);
      } catch (error) {
        console.error("Dashboard error", error);
        toast.error("Failed to load dashboard statistics.");
      } finally {
        setLoading(false);
      }
    };

    fetchDashboardData();
  }, []);

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '80vh' }}>
        <CircularProgress size={60} />
      </Box>
    );
  }

  const statCards = [
    { title: 'Total Properties', value: stats?.totalProperties, icon: <PropertyIcon fontSize="large" />, color: '#6366f1' },
    { title: 'Total Rooms', value: stats?.totalRooms, icon: <RoomIcon fontSize="large" />, color: '#3b82f6' },
    { title: 'Available Rooms', value: stats?.availableRooms, icon: <CheckInIcon fontSize="large" />, color: '#10b981' },
    { title: 'Occupied Rooms', value: stats?.occupiedRooms, icon: <CheckOutIcon fontSize="large" />, color: '#ef4444' },
    { title: "Today's Check-ins", value: stats?.todaysCheckIns, icon: <CheckInIcon fontSize="large" />, color: '#f59e0b' },
    { title: "Today's Check-outs", value: stats?.todaysCheckOuts, icon: <CheckOutIcon fontSize="large" />, color: '#84cc16' },
    { title: 'Active Guests', value: stats?.totalGuests, icon: <GuestIcon fontSize="large" />, color: '#ec4899' },
    { title: 'Monthly Revenue', value: `$${stats?.monthlyRevenue?.toFixed(2)}`, icon: <MoneyIcon fontSize="large" />, color: '#10b981' },
  ];

  return (
    <Box sx={{ p: 1 }}>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3, color: 'text.primary' }}>
        Dashboard Analytics
      </Typography>

      {/* Summary Cards Grid */}
      <Grid container spacing={3} sx={{ mb: 4 }}>
        {statCards.map((card, idx) => (
          <Grid item xs={12} sm={6} md={3} key={idx}>
            <Card
              sx={{
                borderRadius: 4,
                boxShadow: 'none',
                border: '1px solid',
                borderColor: 'divider',
                background: 'background.paper',
                position: 'relative',
                overflow: 'hidden',
                '&::before': {
                  content: '""',
                  position: 'absolute',
                  top: 0,
                  left: 0,
                  width: '6px',
                  height: '100%',
                  backgroundColor: card.color,
                }
              }}
            >
              <CardContent sx={{ display: 'flex', alignItems: 'center', p: 3 }}>
                <Box sx={{ color: card.color, mr: 2 }}>{card.icon}</Box>
                <Box>
                  <Typography variant="body2" color="text.secondary" sx={{ fontWeight: 'medium' }}>
                    {card.title}
                  </Typography>
                  <Typography variant="h5" sx={{ fontWeight: 'bold', mt: 0.5 }}>
                    {card.value}
                  </Typography>
                </Box>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>

      {/* Charts Section */}
      <Grid container spacing={3} sx={{ mb: 4 }}>
        
        {/* Revenue Area Chart */}
        <Grid item xs={12} md={8}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
                Monthly Revenue Performance
              </Typography>
              <Box sx={{ height: 300 }}>
                <ResponsiveContainer width="100%" height="100%">
                  <AreaChart data={charts?.revenueChart}>
                    <defs>
                      <linearGradient id="colorRevenue" x1="0" y1="0" x2="0" y2="1">
                        <stop offset="5%" stopColor="#6366f1" stopOpacity={0.8}/>
                        <stop offset="95%" stopColor="#6366f1" stopOpacity={0}/>
                      </linearGradient>
                    </defs>
                    <CartesianGrid strokeDasharray="3 3" vertical={false} />
                    <XAxis dataKey="label" />
                    <YAxis tickFormatter={(val) => `$${val}`} />
                    <Tooltip formatter={(value) => [`$${value.toFixed(2)}`, 'Revenue']} />
                    <Area type="monotone" dataKey="value" stroke="#6366f1" fillOpacity={1} fill="url(#colorRevenue)" />
                  </AreaChart>
                </ResponsiveContainer>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        {/* Room Status Pie Chart */}
        <Grid item xs={12} md={4}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
                Room Status
              </Typography>
              <Box sx={{ height: 300, display: 'flex', flexDirection: 'column', justifyItems: 'center', alignItems: 'center' }}>
                <ResponsiveContainer width="100%" height="80%">
                  <PieChart>
                    <Pie
                      data={charts?.roomAvailability}
                      cx="50%"
                      cy="50%"
                      innerRadius={60}
                      outerRadius={80}
                      paddingAngle={5}
                      dataKey="count"
                      nameKey="label"
                    >
                      {charts?.roomAvailability?.map((entry, index) => (
                        <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                      ))}
                    </Pie>
                    <Tooltip />
                  </PieChart>
                </ResponsiveContainer>
                {/* Legends */}
                <Box sx={{ display: 'flex', gap: 2, flexWrap: 'wrap', justifyContent: 'center' }}>
                  {charts?.roomAvailability?.map((entry, index) => (
                    <Box key={index} sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                      <Box sx={{ width: 12, height: 12, borderRadius: '50%', bgcolor: COLORS[index % COLORS.length] }} />
                      <Typography variant="caption">{entry.label} ({entry.count})</Typography>
                    </Box>
                  ))}
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        {/* Monthly Bookings Bar Chart */}
        <Grid item xs={12} md={6}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
                Bookings Count Trend
              </Typography>
              <Box sx={{ height: 300 }}>
                <ResponsiveContainer width="100%" height="100%">
                  <BarChart data={charts?.monthlyBookings}>
                    <CartesianGrid strokeDasharray="3 3" vertical={false} />
                    <XAxis dataKey="label" />
                    <YAxis />
                    <Tooltip />
                    <Bar dataKey="count" fill="#ec4899" radius={[4, 4, 0, 0]} />
                  </BarChart>
                </ResponsiveContainer>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        {/* Occupancy Rate Line Chart */}
        <Grid item xs={12} md={6}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
                Occupancy Rate (%)
              </Typography>
              <Box sx={{ height: 300 }}>
                <ResponsiveContainer width="100%" height="100%">
                  <LineChart data={charts?.occupancyRate}>
                    <CartesianGrid strokeDasharray="3 3" vertical={false} />
                    <XAxis dataKey="label" />
                    <YAxis domain={[0, 100]} tickFormatter={(val) => `${val}%`} />
                    <Tooltip formatter={(val) => [`${val}%`, 'Occupancy']} />
                    <Line type="monotone" dataKey="percentage" stroke="#10b981" strokeWidth={3} dot={{ r: 6 }} />
                  </LineChart>
                </ResponsiveContainer>
              </Box>
            </CardContent>
          </Card>
        </Grid>

      </Grid>

      {/* Recent Reservations Table */}
      <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none', mb: 4 }}>
        <CardContent sx={{ p: 3 }}>
          <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
            Recent Reservation Bookings
          </Typography>
          <TableContainer component={Paper} sx={{ boxShadow: 'none', border: 'none' }}>
            <Table sx={{ minWidth: 650 }}>
              <TableHead sx={{ bgcolor: 'action.hover' }}>
                <TableRow>
                  <TableCell sx={{ fontWeight: 'bold' }}>ID</TableCell>
                  <TableCell sx={{ fontWeight: 'bold' }}>Guest Name</TableCell>
                  <TableCell sx={{ fontWeight: 'bold' }}>Property</TableCell>
                  <TableCell sx={{ fontWeight: 'bold' }}>Dates</TableCell>
                  <TableCell sx={{ fontWeight: 'bold' }}>Total Cost</TableCell>
                  <TableCell sx={{ fontWeight: 'bold' }}>Status</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {recent.map((row) => (
                  <TableRow key={row.id} hover>
                    <TableCell>#{row.id}</TableCell>
                    <TableCell>{row.customerName}</TableCell>
                    <TableCell>{row.propertyName}</TableCell>
                    <TableCell>{row.checkIn} to {row.checkOut} ({row.nights} nights)</TableCell>
                    <TableCell>${row.totalAmount?.toFixed(2)}</TableCell>
                    <TableCell>
                      <Chip
                        label={row.status}
                        size="small"
                        color={
                          row.status === 'CHECKED_OUT' ? 'success' :
                          row.status === 'CHECKED_IN' ? 'primary' :
                          row.status === 'CONFIRMED' ? 'info' :
                          row.status === 'CANCELLED' ? 'error' : 'warning'
                        }
                        sx={{ fontWeight: 'bold', borderRadius: '6px' }}
                      />
                    </TableCell>
                  </TableRow>
                ))}
                {recent.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={6} align="center" sx={{ py: 3, color: 'text.secondary' }}>
                      No recent reservations found.
                    </TableCell>
                  </TableRow>
                )}
              </TableBody>
            </Table>
          </TableContainer>
        </CardContent>
      </Card>

    </Box>
  );
};

export default Dashboard;
