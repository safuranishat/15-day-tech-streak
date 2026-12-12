# DoubtLoop – Ask. Learn. Share. Grow.

DoubtLoop is a student-focused question-and-answer platform designed to make collaborative learning easier.

Students can post academic questions, explore doubts shared by others, submit answers, search for topics and mark questions as solved.

The goal is to create a space where students can learn from one another and share knowledge.

## Features

- Post academic questions.
- Organize questions into categories.
- Explore all posted questions.
- Search questions using keywords.
- Filter questions by category.
- View and submit answers.
- Mark questions as solved.
- Track open and solved questions.
- Responsive interface with a light theme.
- Persistent data storage using an H2 database.

## Technology Stack

**Backend**
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA

**Frontend**
- HTML
- CSS
- JavaScript

**Database**
- H2 Database

**Tools**
- Maven
- Git and GitHub
- Visual Studio Code
- GitHub Copilot / AI assistance

## Project Structure

```text
doubtloop/
├── src/
│   └── main/
│       ├── java/com/safura/doubtloop/
│       │   ├── controller/
│       │   ├── entity/
│       │   └── repository/
│       └── resources/
│           ├── static/
│           │   └── index.html
│           └── application.properties
├── screenshots/
├── database-backup/
├── pom.xml
└── README.md
```

## Screenshots

### Homepage
![DoubtLoop Homepage](screenshots/homepage.png)

### Explore Questions
![Explore Questions](screenshots/explore.png)

### Answers
![Question Answers](screenshots/answer.png)

### Solved and Open Questions
![Question Status](screenshots/solved&open.png)

## How to Run the Project

**Prerequisites:** Java 21 and Maven Wrapper.

1. Clone the repository.
2. Open the project directory.
3. Run the application:

```bash
./mvnw spring-boot:run
```

4. Open your browser and visit:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/questions` | Create a question |
| GET | `/api/questions` | Retrieve all questions |
| GET | `/api/questions/search?keyword=Java` | Search questions |
| GET | `/api/questions/categories` | Retrieve categories |
| PUT | `/api/questions/{id}/solve` | Mark a question as solved |
| POST | `/api/questions/{id}/answers` | Submit an answer |
| GET | `/api/questions/{id}/answers` | Retrieve answers |

## AI Usage Documentation

AI tools were used as development assistants throughout the project.

They helped with:
- Understanding Spring Boot concepts.
- Exploring project structure and implementation.
- Generating and refining code.
- Debugging errors.
- Improving the user interface.
- Testing and troubleshooting features.

The project idea, feature selection and final decisions were reviewed and finalized by me.

One important planned feature is **Offline-First Learning Mode**. This was an idea I introduced to make learning resources more accessible even without an internet connection. It is part of the future development roadmap and is not yet implemented.

## Future Improvements

- User registration and login.
- Student, teacher and mentor roles.
- Offline-first learning mode.
- Automatic synchronization when internet connectivity returns.

## Learning Outcome

Through this project, I gained practical experience with Java, Spring Boot, REST APIs, database integration, frontend development, debugging and AI-assisted development.

Built as part of the **Future Makers Hub – 15-Day Tech Streak**.