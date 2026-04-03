import React, { useState, useEffect } from 'react';
import { Box, Typography, Card, CardContent, Rating, Grid } from '@mui/material';
import feedbackService from '../services/feedbackService';

const FeedbackPage = () => {
  const [feedbacks, setFeedbacks] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchFeedback = async () => {
      try {
        const data = await feedbackService.getAll();
        setFeedbacks(data);
      } catch (error) {
        console.error('Failed to fetch feedback', error);
      } finally {
        setLoading(false);
      }
    };
    fetchFeedback();
  }, []);

  if (loading) return <Typography>Loading...</Typography>;

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Customer Feedback</Typography>
      <Grid container spacing={3}>
        {feedbacks.map((f) => (
          <Grid item xs={12} sm={6} md={4} key={f.id}>
            <Card>
              <CardContent>
                <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 1 }}>
                  <Typography variant="subtitle1" fontWeight="bold">
                    {f.customer?.firstName} {f.customer?.lastName}
                  </Typography>
                  <Typography variant="caption" color="text.secondary">
                    {new Date(f.createdAt).toLocaleDateString()}
                  </Typography>
                </Box>
                <Rating value={f.rating} readOnly size="small" sx={{ mb: 1 }} />
                <Typography variant="body2" color="text.secondary">
                  "{f.comment}"
                </Typography>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>
    </Box>
  );
};

export default FeedbackPage;
