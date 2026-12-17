# Postman quick workflow

Base URL: `http://localhost:8081`

1. POST `/api/auth/login`
```json
{"username":"reception","password":"Reception@123"}
```
In Postman enable cookie handling and use the returned session automatically.

2. POST `/api/departments`
```json
{"departmentName":"Neurology","description":"Fictional neurology department","floorNumber":3,"departmentStatus":"ACTIVE"}
```

3. POST `/api/doctors`
```json
{"doctorName":"Dr. Fictional","email":"fictional@example.com","phone":"9000000011","specialization":"Neurologist","qualification":"MBBS, MD","consultationFee":800,"departmentId":1,"availabilityStatus":"AVAILABLE"}
```

4. POST `/api/patients`
```json
{"patientName":"Fictional Patient","email":"fictional.patient@example.com","phone":"9000000012","dateOfBirth":"2000-01-15","gender":"FEMALE","bloodGroup":"A+","address":"Fictional address"}
```

5. POST `/api/appointments`
```json
{"patientId":1,"doctorId":1,"appointmentDate":"2026-12-20","appointmentTime":"10:30:00","reason":"Initial consultation","status":"BOOKED"}
```

Expected status codes: login 200, creations 201, invalid/forbidden 400/403, missing 404.
