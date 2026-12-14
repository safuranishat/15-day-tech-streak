# DoubtLoop – Deployment Documentation

## Live Application

**Live URL:** https://doubtloop.onrender.com

DoubtLoop is deployed online using Render and Docker.

## Deployment Platform

- Platform: Render
- Deployment Type: Docker Web Service
- Source Code: GitHub
- Branch: main
- Runtime: Java 21
- Framework: Spring Boot
- Database: H2

## Docker Configuration

The project includes:

- `Dockerfile` – Builds and runs the Spring Boot application.
- `compose.yaml` – Configures the Docker container and persistent local Docker volume.

The application was tested locally using Docker at:

`http://localhost:8081`

## Cloud Deployment Steps

1. Pushed the DoubtLoop source code to GitHub.
2. Added a Dockerfile and Docker Compose configuration.
3. Connected the GitHub repository to Render.
4. Selected Docker as the deployment environment.
5. Set the root directory to `day-13-project-development/doubtloop`.
6. Selected the free compute plan.
7. Deployed the application successfully.
8. Verified the live application through its public URL.

## Security Configuration

The H2 database console is disabled by default for deployment.

## Free Plan Limitation

The Render free instance may spin down after inactivity. Its local filesystem is temporary, so H2 database records may not persist across restarts or redeployments.

## Deployment Result

**Status: Successfully Deployed**

DoubtLoop is publicly accessible and can be opened through its Render URL.

The project demonstrates application development, Docker containerization, GitHub version control, and cloud deployment.
