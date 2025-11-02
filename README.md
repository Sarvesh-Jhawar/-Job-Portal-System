# Job Portal Application

A modern, full-stack web application built with Spring Boot that connects job seekers with employers. Features a beautiful, responsive UI with a modern Leaf-style theme, role-based authentication, and comprehensive job management capabilities.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.2-purple)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.0-green)

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Project Structure](#project-structure)
- [Usage](#usage)
- [Screenshots](#screenshots)
- [API Endpoints](#api-endpoints)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### For Job Seekers 👤
- **User Registration & Authentication**: Secure signup and login system
- **Browse Jobs**: View all available job listings with detailed information
- **Search Functionality**: Search jobs by title, company, or location
- **Job Details**: View comprehensive job descriptions, company info, salary, and location
- **Apply for Jobs**: One-click job application system
- **Application Tracking**: View status of all submitted applications
- **Dashboard**: Personalized dashboard with available opportunities
- **Responsive Design**: Mobile-friendly interface for on-the-go access

### For Employers 🏢
- **Employer Registration**: Dedicated registration for companies
- **Post Jobs**: Create and publish job openings with detailed descriptions
- **Manage Listings**: View and manage all posted jobs
- **Dashboard**: Overview of job postings and statistics
- **Application Management**: View applications for posted jobs (ready for future enhancement)

### General Features 🌟
- **Modern UI/UX**: Beautiful, modern interface with Leaf-style theme
- **Role-Based Access Control**: Separate dashboards for applicants and employers
- **Secure Authentication**: Spring Security integration with password encryption
- **Public Job Listings**: Browse jobs without authentication
- **Real-time Search**: Instant search results as you type
- **Responsive Layout**: Works seamlessly on desktop, tablet, and mobile devices
- **Error Handling**: User-friendly error and success messages

## 🛠️ Technologies Used

### Backend
- **Java 21**: Modern Java programming language
- **Spring Boot 3.5.7**: Application framework
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database abstraction layer
- **MySQL 8.0**: Relational database management
- **Thymeleaf**: Server-side template engine

### Frontend
- **Bootstrap 5.3.2**: CSS framework for responsive design
- **Font Awesome 6.4.0**: Icon library
- **Custom CSS**: Modern Leaf-style theme with gradients and animations
- **JavaScript**: Enhanced user interactions

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK) 21** or higher
- **Maven 3.6+** (for dependency management)
- **MySQL 8.0** or higher
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)
- **Web Browser** (Chrome, Firefox, Edge, or Safari)

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd JobPortal
```

### 2. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE jobportal2;
```

Or use your preferred database name and update the configuration accordingly.

### 3. Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal2
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

**Note**: Replace `your_username` and `your_password` with your MySQL credentials.

### 4. Build and Run

#### Using Maven:

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

#### Using IDE:

1. Import the project into your IDE
2. Wait for Maven to download dependencies
3. Run `JobPortalApplication.java`
4. Application will start on `http://localhost:8080`

### 5. Access the Application

Open your web browser and navigate to:
```
http://localhost:8080
```

## ⚙️ Configuration

### Application Properties

Key configuration options in `application.properties`:

- **Database Connection**: Configure MySQL connection details
- **JPA Settings**: `ddl-auto=update` automatically creates/updates database schema
- **SQL Logging**: `show-sql=true` displays SQL queries in console (disable in production)

### Security Configuration

The application uses Spring Security with:
- Role-based access control (APPLICANT, EMPLOYER)
- Form-based authentication
- Password encryption (BCrypt)
- Protected routes for authenticated users

## 📁 Project Structure

```
JobPortal/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tech/JobPortal/
│   │   │       ├── conifg/           # Configuration classes
│   │   │       │   ├── AppConfig.java
│   │   │       │   └── SecurityConfig.java
│   │   │       ├── controller/       # Request handlers
│   │   │       │   ├── AuthController.java
│   │   │       │   ├── ApplicantController.java
│   │   │       │   └── EmployerController.java
│   │   │       ├── entity/           # JPA entities
│   │   │       │   ├── User.java
│   │   │       │   ├── Job.java
│   │   │       │   └── Application.java
│   │   │       ├── repository/       # Data access layer
│   │   │       │   ├── UserRepository.java
│   │   │       │   ├── JobRepository.java
│   │   │       │   └── ApplicationRepository.java
│   │   │       ├── service/          # Business logic
│   │   │       │   ├── UserService.java
│   │   │       │   ├── JobService.java
│   │   │       │   └── ApplicationService.java
│   │   │       ├── dto/              # Data transfer objects
│   │   │       │   └── RegisterDTO.java
│   │   │       └── util/             # Utility classes
│   │   │           └── RoleConstants.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css     # Custom styling
│   │       │   ├── js/
│   │       │   │   └── main.js       # JavaScript files
│   │       │   └── images/           # Static images
│   │       ├── templates/            # Thymeleaf templates
│   │       │   ├── index.html        # Home page
│   │       │   ├── login.html        # Login page
│   │       │   ├── register.html    # Registration page
│   │       │   ├── job-list.html     # Jobs listing
│   │       │   ├── job-details.html  # Job details
│   │       │   ├── post-job.html     # Post job form
│   │       │   ├── applicant-dashboard.html
│   │       │   ├── employer-dashboard.html
│   │       │   ├── my-applications.html
│   │       │   └── my-jobs.html
│   │       └── application.properties
│   └── test/                         # Test files
├── pom.xml                           # Maven configuration
└── README.md                         # This file
```

## 💻 Usage

### As a Job Seeker

1. **Register**: Click "Register" and select "Find Jobs (Job Seeker)"
2. **Login**: Use your email and password to log in
3. **Browse Jobs**: View available positions on your dashboard
4. **Search**: Use the search bar to find specific jobs
5. **Apply**: Click "Apply Now" on any job listing
6. **Track Applications**: View your application status in "My Applications"

### As an Employer

1. **Register**: Click "Register" and select "Post Jobs (Employer)"
2. **Login**: Use your email and password to log in
3. **Post Job**: Click "Post a New Job" from the dashboard
4. **Fill Details**: Enter job title, company, location, salary, and description
5. **Manage Jobs**: View all your posted jobs in "My Jobs"
6. **View Applications**: See applications for your jobs (future feature)

### Public Access

- Anyone can browse jobs without registration
- View job details and company information
- Search for jobs by keyword
- Registration required only for applying or posting

## 📸 Screenshots

### Home Page
- Modern hero section with call-to-action buttons
- Featured jobs display
- Search functionality
- Feature highlights section

### Dashboard (Applicant)
- Personalized welcome message
- Job listings with apply buttons
- Search functionality
- Quick access to applications

### Dashboard (Employer)
- Job posting statistics
- List of posted jobs
- Quick action to post new jobs
- Job management tools

### Job Details
- Comprehensive job information
- Company details
- Location and salary information
- Application button

## 🔌 API Endpoints

### Public Endpoints
- `GET /` - Home page
- `GET /jobs` - List all jobs (supports search query parameter)
- `GET /job/{id}` - View job details
- `GET /signup` - Registration page
- `POST /signup` - Register new user
- `GET /login` - Login page
- `POST /login` - Authenticate user

### Applicant Endpoints (Requires Authentication)
- `GET /applicant/dashboard` - Applicant dashboard
- `GET /applicant/search?keyword={keyword}` - Search jobs
- `GET /applicant/job/{id}` - View job details
- `POST /applicant/apply/{id}` - Apply for a job
- `GET /applicant/applications` - View my applications

### Employer Endpoints (Requires Authentication)
- `GET /employer/dashboard` - Employer dashboard
- `GET /employer/post-job` - Post job form
- `POST /employer/post-job` - Submit new job
- `GET /employer/my-jobs` - View posted jobs

## 🔮 Future Enhancements

- [ ] Email notifications for applications
- [ ] Resume upload functionality
- [ ] Advanced filtering (salary range, job type, experience level)
- [ ] User profiles with skills and experience
- [ ] Employer can view and manage applications
- [ ] Job bookmarking/favorites
- [ ] Pagination for job listings
- [ ] Admin panel for user management
- [ ] Job categories and tags
- [ ] Company profiles and branding
- [ ] Application status updates
- [ ] Interview scheduling
- [ ] REST API for mobile applications

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

Job Portal Development Team

## 📧 Support

For support, email support@jobportal.com or open an issue in the repository.

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Bootstrap for the CSS framework
- Font Awesome for the icon library
- All contributors and users of this project

---

**Made with ❤️ using Spring Boot**

