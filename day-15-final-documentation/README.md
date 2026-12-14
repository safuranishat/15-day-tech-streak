# DoubtLoop – Ask. Learn. Share. Grow.

DoubtLoop is a student-focused question-and-answer platform designed to make collaborative learning easier.

Students can ask academic questions, explore doubts shared by others, submit answers, and help one another learn.

Built as the final project of the Future Makers Hub (FMH) – 15-Day Tech Streak.

## Features

- User registration and login.
- Student, teacher, and mentor role selection.
- User profiles.
- Post academic questions.
- Organize questions into categories.
- Search and filter questions.
- Submit answers.
- Mark questions as solved.
- Edit and delete your own questions and answers.
- Upvote answers with one vote per user.
- Responsive interface with a light theme.

## Offline Learning Mode

An initial version of Offline Learning Mode is implemented.

- Online/offline connection indicator.
- Save and restore question drafts using localStorage.
- Service worker caches the application shell.
- Cached content can be used when the network is unavailable.

Offline question submission, offline question search, and automatic synchronization are planned future improvements.

## Technology Stack

| Area | Technologies |
|---|---|
| Backend | Java 21, Spring Boot 4.2.0 |
| APIs | Spring Web MVC |
| Database Access | Spring Data JPA, Hibernate |
| Database | H2 |
| Frontend | HTML, CSS, JavaScript |
| Offline Support | Service Workers, localStorage, Web App Manifest |
| Build Tool | Maven |
| Version Control | Git and GitHub |

## Screenshots

### Homepage
![Homepage](screenshots/homepage.png)

### Explore Questions
![Explore Questions](screenshots/explore.png)

### Answers
![Answers](screenshots/answer.png)

### Solved and Open Questions
![Question Status](screenshots/solved%26open.png)

## How to Run

Prerequisite: Java 21.

Clone the main repository:

```bash
git clone https://github.com/safuranishat/15-day-tech-streak.git
