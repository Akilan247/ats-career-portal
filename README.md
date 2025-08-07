# ATS Career Portal 🚀

A full-stack Applicant Tracking System (ATS) that enables users to browse jobs, apply with resumes, and allows admins to manage job postings and applications. Built with Java Spring Boot and React.

## 💻 Tech Stack

- **Backend**: Spring Boot, Spring Security, JWT Authentication, JPA/Hibernate
- **Frontend**: React.js, Bootstrap
- **Database**: MySQL
- **Tools**: Maven, npm, Postman

## ✨ Features

- ✅ User registration and login with role-based access (Applicant, Admin)
- ✅ Job listing and application submission with resume upload
- ✅ Admin dashboard for job management and application tracking
- ✅ JWT-based authentication with secure API access
- ✅ Resume upload and view functionality

## 📦 Getting Started

### Backend Setup

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend Setup

```bash
cd frontend
npm install
npm start
```

### Environment Setup

Create a `.env` file or set the following environment variables:

```env
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/ats
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=your_password
JWT_SECRET=your_jwt_secret
```

## 🧪 Testing

Run backend unit tests using:

```bash
mvn test
```

## 🔮 Future Enhancements

- **Email Notifications**: Auto-send confirmation emails for job applications and admin job posting updates.
- **Resume Parsing**: Automatically extract structured data from uploaded resumes to simplify form filling.
- **Advanced Job Filters**: Enable filtering jobs by location, experience level, salary range, and tech stack.
- **Third-party Authentication**: Add Google and LinkedIn login support for easier user onboarding.
- **Role-Based Dashboards**: Custom dashboards and features based on user roles like Admin, Recruiter, and Applicant.

## 👨‍💻 Author

[Akilan247](https://github.com/Akilan247)
