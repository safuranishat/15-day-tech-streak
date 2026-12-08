[![Java CI](https://github.com/safuranishat/15-day-tech-streak/actions/workflows/day10-ci.yml/badge.svg)](https://github.com/safuranishat/15-day-tech-streak/actions/workflows/day10-ci.yml)

# Day 10 - Testing and CI/CD

## Overview
Practiced automated testing and Continuous Integration (CI) using JUnit 5, Mockito, MockMvc, and GitHub Actions.

## Concepts Learned
- Unit Testing
- Integration Testing
- JUnit 5
- Mockito
- MockMvc
- Continuous Integration (CI)
- GitHub Actions

## Tests Implemented

### TaskServiceTest
- Retrieve all tasks
- Retrieve a task by ID
- Create a task
- Update a task
- Delete a task
- Handle task not found exception

### TaskControllerTest
- Get all tasks
- Get a task by ID
- Create a task

## Test Results
- Total tests: 10
- Failures: 0
- Errors: 0
- Status: BUILD SUCCESS

## CI/CD
Configured GitHub Actions to automatically run Maven tests on every push and pull request.

## Technologies Used
Java 21, Spring Boot, Maven, JUnit 5, Mockito, MockMvc, GitHub Actions.
