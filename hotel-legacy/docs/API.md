# Ejemplos de la API

```bash
# Habitaciones
curl http://localhost:8080/api/rooms
curl http://localhost:8080/api/rooms/1
curl -X POST http://localhost:8080/api/rooms -H "Content-Type: application/json" \
  -d '{"number":"301","type":"DOUBLE","pricePerNight":130.00}'

# Huéspedes
curl http://localhost:8080/api/guests
curl -X POST http://localhost:8080/api/guests -H "Content-Type: application/json" \
  -d '{"name":"Maria Gomez","email":"maria@example.com"}'

# Reservas
curl http://localhost:8080/api/bookings
curl -X POST http://localhost:8080/api/bookings -H "Content-Type: application/json" \
  -d '{"roomId":1,"guestId":1,"checkIn":"2030-01-10","checkOut":"2030-01-13"}'
```

Tip: usa `curl -i` para ver también el código de estado HTTP.
