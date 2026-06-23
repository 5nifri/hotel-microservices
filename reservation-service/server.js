const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
const { startConsumer } = require('./consumer');

const eurekaClient = require('./eureka');
eurekaClient.start(error => {
    console.log('Eureka enregistré:', error || 'OK');
});

const app = express();
app.use(express.json());
app.use(cors());

// Connexion MongoDB
mongoose.connect('mongodb://localhost:27017/hotel_reservations')
    .then(() => console.log('MongoDB connecté'))
    .catch(err => console.log('Erreur MongoDB:', err));

// Schéma Réservation
const reservationSchema = new mongoose.Schema({
    chambreId: Number,
    clientNom: String,
    clientEmail: String,
    dateArrivee: Date,
    dateDepart: Date,
    statut: { type: String, default: 'EN_ATTENTE' }
});

const Reservation = mongoose.model('Reservation', reservationSchema);

// Routes
app.get('/reservations', async (req, res) => {
    const reservations = await Reservation.find();
    res.json(reservations);
});

app.get('/reservations/:id', async (req, res) => {
    const reservation = await Reservation.findById(req.params.id);
    res.json(reservation);
});

app.post('/reservations', async (req, res) => {
    const reservation = new Reservation(req.body);
    await reservation.save();
    res.status(201).json(reservation);
});

app.delete('/reservations/:id', async (req, res) => {
    await Reservation.findByIdAndDelete(req.params.id);
    res.json({ message: 'Réservation supprimée' });
});

app.listen(8082, () => {
    console.log('Reservation Service démarré sur port 8082');
});