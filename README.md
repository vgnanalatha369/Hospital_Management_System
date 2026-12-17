# Smart Hospital Appointment & Patient Management System

**Project:** HospitalManagementSystem  
**Package:** `com.example.hospital`  
**Stack:** Java 17, Spring Boot 3.4.5, Spring Web, Spring Data JPA, Hibernate, MySQL 8, Spring Security, HTML, CSS, JavaScript, Maven.

## Setup
1. Install JDK 17+, Maven 3.8+, MySQL 8+.
2. Open this folder in VS Code.
3. The default MySQL connection is username `root`, password `root`. If your MySQL credentials differ, set environment variables `DB_USERNAME` and `DB_PASSWORD` before starting the app (or update `application.properties`).
4. Run `database/schema.sql` in MySQL Workbench if you want to create the database manually. The JDBC URL can also create it automatically.
5. In the project root terminal run `mvn clean spring-boot:run`.
6. Backend URL: `http://localhost:8080`.
7. Open `frontend/index.html` using VS Code Live Server.

## Demo login accounts
| Role | Username | Password |
|---|---|---|
| ADMIN | admin | admin123 |
| RECEPTIONIST | receptionist | reception123 |
| DOCTOR | doctor | doctor123 |
| PATIENT | patient | patient123 |

HTTP Basic authentication is used for this educational demo. These are in-memory demo users, not patient-created accounts. Change the security configuration before deployment.

## Modules
- Department CRUD: `/api/departments`
- Doctor CRUD and filters: `/api/doctors`
- Patient registration/search: `/api/patients`
- Appointment booking/status/history: `/api/appointments`
- Consultation records: `/api/medical-records`
- Payments/history/status: `/api/payments`

Import `postman/HospitalManagementSystem.postman_collection.json` into Postman. Collection authentication is preconfigured for the admin demo user. Change the collection authorization tab to test other roles. Sample rows are preloaded, so IDs 1 are available.

## Sample request JSON

Department:
```json
{"departmentName":"Cardiology","description":"Heart and cardiovascular treatment","floorNumber":2,"departmentStatus":"ACTIVE"}
```
Doctor:
```json
{"doctorName":"Dr. Arun Kumar","email":"arun@hospital.com","phone":"9876543210","specialization":"Cardiologist","qualification":"MBBS, MD","consultationFee":700,"departmentId":1,"availabilityStatus":"AVAILABLE"}
```
Patient:
```json
{"patientName":"Rahul Sharma","email":"rahul@gmail.com","phone":"9876543211","dateOfBirth":"2002-05-15","gender":"MALE","bloodGroup":"O+","address":"Mysuru, Karnataka"}
```
Appointment:
```json
{"patientId":1,"doctorId":1,"appointmentDate":"2026-12-20","appointmentTime":"10:30:00","reason":"Regular heart checkup","status":"BOOKED"}
```
Medical record:
```json
{"patientId":1,"doctorId":1,"appointmentId":1,"symptoms":"Chest discomfort and fatigue","diagnosis":"Requires further clinical evaluation","prescription":"As prescribed by the doctor","notes":"Follow-up recommended"}
```
Payment:
```json
{"patientId":1,"appointmentId":1,"amount":700,"paymentMethod":"UPI","paymentStatus":"PAID"}
```

## Business rules implemented
- A patient and doctor must exist before booking.
- Doctor must be AVAILABLE.
- Appointment date cannot be in the past.
- A doctor cannot be double-booked for the same date and time.
- Only BOOKED or CONFIRMED appointments can be rescheduled.
- A cancelled appointment cannot be marked COMPLETED.
- A consultation record is required before completing an appointment.
- A medical record's patient and doctor must match its appointment; one record per appointment.
- Payment patient must match appointment patient and payment amount must match consultation fee.

## Important production limitations
This is a runnable learning/portfolio project, not a certified clinical information system. The frontend provides basic module navigation and appointment booking; create/update/delete operations can be tested through the included Postman collection. No real payment gateway is connected. Demo accounts are in-memory, passwords are not production-secure, and ownership-level authorization linking a login to a particular patient/doctor must be added before real deployment. Do not use real patient data.

## GitHub
```bash
git init
git add .
git commit -m "Initial hospital management system"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/HospitalManagementSystem.git
git push -u origin main
```
