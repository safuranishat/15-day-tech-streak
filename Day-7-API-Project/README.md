# Day 7 – APIs & REST
### FMH 15-Day Tech Streak

## Project: API Explorer Report

### 1. Objective
To explore REST APIs using Hoppscotch and JSONPlaceholder by sending HTTP requests and understanding their responses.

### 2. Tools Used
- Hoppscotch – API Client
- JSONPlaceholder – Practice REST API
- HTTP – Communication Protocol
- JSON – Data Format

### 3. API Requests and Observations

| Activity | Method | Endpoint | Expected Status | Observation |
|---|---|---|---|---|
| Retrieve one post | GET | /posts/1 | 200 OK | Received one JSON object. |
| Retrieve all posts | GET | /posts | 200 OK | Received an array of posts. |
| Filter posts | GET | /posts?userId=1 | 200 OK | Retrieved posts belonging to user 1. |
| Create a post | POST | /posts | 201 Created | Received a simulated created object. |
| Update a post | PUT | /posts/1 | 200 OK | Updated the complete resource representation. |
| Partially update | PATCH | /posts/1 | 200 OK | Updated only the specified field. |
| Delete a post | DELETE | /posts/1 | 200 OK | Received a simulated delete response. |

### 4. What is JSON?

JSON (JavaScript Object Notation) is a lightweight format used to exchange structured data between applications.

It uses:
- Objects `{ }`
- Arrays `[ ]`
- Key-value pairs
- Strings, numbers and Boolean values.

### 5. Request-Response Cycle

1. The client sends an HTTP request to the server.
2. The server receives and processes the request.
3. The server performs the required operation.
4. The server sends an HTTP response containing a status code and data.
5. The client displays the received information.

### 6. Frontend, Backend and Database Connection

An API connects the frontend application with the backend server. When a student uses a frontend application to view course details, the frontend sends an API request to the backend. The backend processes the request, interacts with the database to retrieve the required information, and returns the response in JSON format. The frontend then displays the information to the student.

### 7. PUT vs PATCH

- PUT generally replaces the complete resource.
- PATCH updates only specific fields of a resource.

### 8. Learning Reflection

I understood how APIs allow applications to communicate using HTTP requests and responses. I also learned how to work with different HTTP methods and read JSON responses.

### 9. Conclusion

Successfully explored REST APIs using Hoppscotch and JSONPlaceholder. Practised GET, POST, PUT, PATCH and DELETE requests and understood the basics of API communication.

### 10. Screenshots

Screenshots of the API requests and their responses are available in the `screenshots` folder.
