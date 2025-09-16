import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080', // l'URL del tuo backend Spring
  headers: {
    'Content-Type': 'application/json',
  },
});

export default api;
