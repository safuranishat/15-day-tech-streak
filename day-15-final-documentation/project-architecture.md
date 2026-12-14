# DoubtLoop – Project Architecture

## Overview
DoubtLoop is a student question-and-answer platform built using Java 21, Spring Boot, HTML, CSS, JavaScript and H2.

## Architecture Flow

User
  |
  v
Frontend (HTML, CSS, JavaScript)
  |
  v
Spring Boot Controllers
  |
  +-- AuthController
  +-- ProfileController
  +-- QuestionController
  +-- AnswerController
  |
  v
AuthService
  |
  v
Spring Data JPA Repositories
  |
  v
H2 Database

## Main Components

### Controllers
- AuthController: registration, login and logout.
- ProfileController: user profile operations.
- QuestionController: question operations.
- AnswerController: answers and voting.

### Entities
- User
- UserRole
- Question
- Answer
- AnswerVote

### Service
- AuthService: authentication logic.

### Frontend
HTML, CSS and JavaScript.

### Database
H2 stores users, questions, answers and votes.

## Offline Learning Mode
- Online/offline status detection.
- Save and restore question drafts using localStorage.
- Service worker caches the application shell.
- Offline submission and automatic synchronization are future improvements.
