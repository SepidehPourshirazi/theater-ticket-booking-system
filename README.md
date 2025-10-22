# 🎭 Theater Ticket Booking System – Spring Boot Project

## 📖 Project Overview
This project is a **Theater Ticket Booking System** developed using **Spring Boot**.  
It demonstrates a layered architecture with **Controller, Service, Repository, and Entity classes**, implementing REST APIs for managing theaters, shows, and tickets.  

The goal is to simulate an online ticket booking platform where customers can view available shows, reserve tickets, and manage their bookings.

---

## ✨ Features
- Manage **theaters** and their available shows.  
- View **available seats** for each show.  
- **Book tickets** for a specific show.  
- **Cancel tickets** with validation.  
- RESTful API endpoints for all major operations.  
- Separation of concerns via Controller, Service, and Repository layers.  

---

## 🏗️ System Design

### Architecture
The project follows the standard **Spring Boot layered architecture**:  

- **Controller Layer** → Handles HTTP requests (`/tickets`, `/shows`, `/theaters`).  
- **Service Layer** → Contains business logic for ticket booking and validation.  
- **Repository Layer** → Interacts with the database for CRUD operations.  
- **Entity/Model Layer** → Defines domain objects such as `Theater`, `Show`, `Ticket`, and `Customer`.  

### Example Classes
- `TheaterController.java` → REST endpoints for theater and show management.  
- `TicketController.java` → REST endpoints for ticket booking and cancellation.  
- `TicketService.java` → Business logic for seat allocation and booking rules.  
- `TheaterRepository.java` / `TicketRepository.java` → Data access interfaces.  
- `Ticket.java`, `Theater.java`, `Show.java`, `Customer.java` → Entities mapped to DB.  

---

## ⚙️ Technical Details
- **Framework:** Spring Boot  
- **Language:** Java  
- **Build Tool:** Maven (or Gradle)  
- **Database:** H2 (in-memory, for development) or MySQL/MongoDB (for persistence)  
- **Tools & Dependencies:**  
  - Spring Web (REST APIs)  
  - Spring Data JPA / MongoDB  
  - Lombok (optional, for boilerplate reduction)  
  - H2 Console for testing  

---

## 🚀 How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/theater-ticket-booking.git
   cd theater-ticket-booking

