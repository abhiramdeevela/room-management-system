import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { toast } from 'react-toastify';
import {
  Box,
  Typography,
  Button,
  Grid,
  Card,
  CardContent,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  CircularProgress
} from '@mui/material';
import {
  Download as DownloadIcon,
  Description as ExcelIcon,
  PictureAsPdf as PdfIcon
} from '@mui/icons-material';
import {
  ResponsiveContainer,
  ComposedChart,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  Bar,
  Line
} from 'recharts';

const Reports = () => {
  const [charts, setCharts] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchReportsData = async () => {
      try {
        const response = await api.get('/api/dashboard/charts');
        setCharts(response.data);
      } catch (error) {
        toast.error('Failed to load reports charts.');
      } finally {
        setLoading(false);
      }
    };
    fetchReportsData();
  }, []);

  const handleExportExcel = () => {
    toast.info('Downloading Excel Reservations Report...');
    const token = localStorage.getItem('token');
    // Using simple window.open or fetch with bearer token download
    fetch('http://localhost:8080/api/reports/reservations/export', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
      .then(response => response.blob())
      .then(blob => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `reservations_report_${new Date().toISOString().slice(0,10)}.xlsx`;
        document.body.appendChild(a);
        a.click();
        a.remove();
        toast.success('Excel downloaded successfully!');
      })
      .catch(() => toast.error('Failed to download Excel file.'));
  };

  const handleExportPdf = () => {
    toast.info('Generating PDF Revenue Report...');
    const token = localStorage.getItem('token');
    fetch('http://localhost:8080/api/reports/revenue/export', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
      .then(response => response.blob())
      .then(blob => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `revenue_report_${new Date().toISOString().slice(0,10)}.pdf`;
        document.body.appendChild(a);
        a.click();
        a.remove();
        toast.success('PDF generated and downloaded!');
      })
      .catch(() => toast.error('Failed to generate PDF.'));
  };

  // Combine monthly bookings and revenue for a dual-axis composite chart
  const getCompositeData = () => {
    if (!charts) return [];
    return charts.revenueChart.map((revPoint, index) => {
      const bookingPoint = charts.monthlyBookings[index];
      return {
        name: revPoint.label,
        Revenue: revPoint.value,
        Bookings: bookingPoint ? bookingPoint.count : 0
      };
    });
  };

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', my: 5 }}><CircularProgress /></Box>
    );
  }

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>System Reports</Typography>

      {/* Export Cards */}
      <Grid container spacing={3} sx={{ mb: 4 }}>
        <Grid item xs={12} sm={6}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none', bgcolor: 'background.paper' }}>
            <CardContent sx={{ p: 4, display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
              <ExcelIcon color="primary" sx={{ fontSize: 60, mb: 2 }} />
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 1 }}>Reservations spreadsheet (Excel)</Typography>
              <Typography variant="body2" color="text.secondary" align="center" sx={{ mb: 3 }}>
                Generate and download an Excel spreadsheet containing a listing of all reservations, stay nights, customer info, properties, costs, and check-in logs.
              </Typography>
              <Button variant="contained" startIcon={<DownloadIcon />} onClick={handleExportExcel} sx={{ borderRadius: 2 }}>
                Export Excel Spreadsheet
              </Button>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6}>
          <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none', bgcolor: 'background.paper' }}>
            <CardContent sx={{ p: 4, display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
              <PdfIcon color="error" sx={{ fontSize: 60, mb: 2 }} />
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 1 }}>Revenue Statement (PDF)</Typography>
              <Typography variant="body2" color="text.secondary" align="center" sx={{ mb: 3 }}>
                Generate a formal PDF statement containing the monthly financial transaction receipts, completed bookings aggregates, tax percentages, and net revenue summaries.
              </Typography>
              <Button variant="contained" color="error" startIcon={<DownloadIcon />} onClick={handleExportPdf} sx={{ borderRadius: 2 }}>
                Export PDF Statement
              </Button>
            </CardContent>
          </Card>
        </Grid>
      </Grid>

      {/* Composite Analytical Chart */}
      <Card sx={{ borderRadius: 4, border: '1px solid', borderColor: 'divider', boxShadow: 'none', mb: 4 }}>
        <CardContent sx={{ p: 3 }}>
          <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 3 }}>Composite Bookings & Revenue Analysis</Typography>
          <Box sx={{ height: 350 }}>
            <ResponsiveContainer width="100%" height="100%">
              <ComposedChart data={getCompositeData()}>
                <CartesianGrid strokeDasharray="3 3" vertical={false} />
                <XAxis dataKey="name" />
                <YAxis yAxisId="left" tickFormatter={(val) => `$${val}`} />
                <YAxis yAxisId="right" orientation="right" />
                <Tooltip />
                <Legend />
                <Bar yAxisId="left" dataKey="Revenue" fill="#6366f1" radius={[4, 4, 0, 0]} />
                <Line yAxisId="right" type="monotone" dataKey="Bookings" stroke="#ec4899" strokeWidth={3} />
              </ComposedChart>
            </ResponsiveContainer>
          </Box>
        </CardContent>
      </Card>
    </Box>
  );
};

export default Reports;
