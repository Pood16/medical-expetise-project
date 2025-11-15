# Enhanced Medical Tele-Expertise System

A comprehensive healthcare platform that facilitates remote medical consultations between general practitioners and specialists, optimizing patient care workflows through digital collaboration.

## Overview

This system enables healthcare professionals to collaborate remotely, allowing general practitioners to request specialist opinions for complex cases while maintaining efficient patient care workflows. The platform manages the entire patient journey from admission to treatment completion.

## Features

### Multi-Role Authentication
- **Nurses**: Patient registration, vital signs collection, waiting queue management
- **General Practitioners**: Patient consultations, expertise requests, treatment decisions
- **Specialists**: Profile management, availability scheduling, expertise responses

### Core Functionality
- Real-time specialist availability with 30-minute time slot scheduling
- Priority-based expertise requests (URGENT/NORMAL/NON-URGENT)
- Comprehensive patient data management and vital signs tracking
- Automated consultation status transitions and workflow orchestration
- Stream API integration for filtering specialists by specialty and fees

### Security Features
- BCrypt password hashing
- CSRF protection
- Role-based authentication filters
- Session-based stateful authentication

## Technology Stack

- **Backend**: Jakarta EE 11, Java 17
- **Web Framework**: Servlets, JSP, JSTL
- **Database**: MySQL with JPA/Hibernate 7.1
- **Security**: BCrypt, CSRF protection
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito
- **Server**: Apache Tomcat

## Prerequisites

- Java 17 or higher
- Apache Maven 3.6+
- MySQL 8.0+
- Apache Tomcat 10+

## Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Brief4-medical-tele-experties
   ```

2. **Database Setup**
   - Create a MySQL database named `medical_tele_expertise`
   - Update database configuration in `src/main/resources/META-INF/persistence.xml`

3. **Build the project**
   ```bash
   mvn clean compile
   ```

4. **Package the application**
   ```bash
   mvn clean package
   ```

5. **Deploy to Tomcat**
   - Copy the generated WAR file from `target/enhanced_medical_tele_experties-1.0-SNAPSHOT.war`
   - Deploy to your Tomcat webapps directory

## Configuration

### Database Configuration
Update the persistence.xml file with your database credentials:
```xml
<property name="jakarta.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/medical_tele_expertise"/>
<property name="jakarta.persistence.jdbc.user" value="your_username"/>
<property name="jakarta.persistence.jdbc.password" value="your_password"/>
```

### Application Startup
The system includes an `ApplicationStartupListener` that initializes default staff members on first run.

## Usage

### For Nurses
1. Search for existing patients or register new ones
2. Collect and record vital signs
3. Add patients to the waiting queue

### For General Practitioners
1. Select patients from the waiting queue
2. Create consultations with observations
3. Request specialist expertise when needed
4. Complete treatments or await specialist responses

### For Specialists
1. Configure profile and consultation fees
2. Manage availability time slots
3. Review and respond to expertise requests
4. Provide medical opinions and recommendations

## Project Structure

```
src/main/java/org/medical/experties/enhanced_medical_tele_experties/
├── config/          # JPA configuration
├── controller/      # Servlet controllers
├── dao/            # Data Access Objects
├── entity/         # JPA entities
├── enums/          # Application enums
├── filter/         # Authentication filters
├── service/        # Business logic services
└── util/           # Utility classes

src/main/webapp/
├── WEB-INF/views/  # JSP view templates
├── assets/css/     # Stylesheets
└── index.jsp       # Landing page
```

## API Endpoints

### Authentication
- `POST /login` - User authentication
- `POST /logout` - User logout

### Nurse Module
- `GET /nurse/dashboard` - Nurse dashboard
- `POST /nurse/patient/register` - Patient registration
- `POST /nurse/vital-signs` - Record vital signs

### General Practitioner Module
- `GET /generalist/dashboard` - Practitioner dashboard
- `POST /generalist/consultation` - Create consultation
- `POST /generalist/expertise/request` - Request expertise

### Specialist Module
- `GET /specialist/dashboard` - Specialist dashboard
- `GET /specialist/requests` - View expertise requests
- `POST /specialist/response` - Respond to expertise

