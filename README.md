# FSAD Booking Application

## Database
Create database in MySQL:

CREATE DATABASE fsadendexam;

## Run Project
1. Import as Maven Project in STS/IntelliJ
2. Update MySQL username and password in application.properties
3. Run ExamApplication.java

## Postman APIs

### Add Booking
POST
http://localhost:8080/addbooking

Sample JSON:
{
    "bookingId": 101,
    "name": "Vignathri",
    "date": "2026-05-02",
    "status": "Confirmed",
    "location": "Hyderabad"
}

### Delete Booking
DELETE
http://localhost:8080/deletebooking/101
