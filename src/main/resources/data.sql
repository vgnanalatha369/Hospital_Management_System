INSERT IGNORE INTO departments (department_id, department_name, description, floor_number, department_status)
VALUES (1, 'Cardiology', 'Heart and cardiovascular treatment', 2, 'ACTIVE');

INSERT IGNORE INTO doctors (doctor_id, doctor_name, email, phone, specialization, qualification, consultation_fee, department_id, availability_status)
VALUES (1, 'Dr. Arun Kumar', 'arun@hospital.com', '9876543210', 'Cardiologist', 'MBBS, MD', 700.00, 1, 'AVAILABLE');

INSERT IGNORE INTO patients (patient_id, patient_name, email, phone, date_of_birth, gender, blood_group, address, registered_at)
VALUES (1, 'Rahul Sharma', 'rahul@gmail.com', '9876543211', '2002-05-15', 'MALE', 'O+', 'Mysuru, Karnataka', NOW());

INSERT IGNORE INTO appointments (appointment_id, patient_id, doctor_id, appointment_date, appointment_time, reason, status, created_at)
VALUES (1, 1, 1, '2027-01-20', '10:30:00', 'Regular heart checkup', 'COMPLETED', NOW());

INSERT IGNORE INTO medical_records (record_id, patient_id, doctor_id, appointment_id, symptoms, diagnosis, prescription, notes, record_date)
VALUES (1, 1, 1, 1, 'Chest discomfort and fatigue', 'Requires further clinical evaluation', 'As prescribed by the doctor', 'Follow-up recommended', NOW());

INSERT IGNORE INTO payments (payment_id, patient_id, appointment_id, amount, payment_method, payment_status, transaction_date)
VALUES (1, 1, 1, 700.00, 'UPI', 'PAID', NOW());
