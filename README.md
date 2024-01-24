<div align="center">
  <h1 align="center">CV Generator Back-End</h3>
</div>

<details>
  <summary>Table of Contents</summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
      </ul>
    </li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation">Installation</a></li>
      </ul>
    </li>
    <li><a href="#usage">Usage</a></li>
    <li><a href="#api-documentation">API Documentation</a></li>
    <li><a href="#roadmap">Roadmap</a></li>
    <li><a href="#contributing">Contributing</a></li>
    <li><a href="#license">License</a></li>
    <li><a href="#contact">Contact</a></li>
  </ol>
</details>

## About The Project

The CV Generator Back-End is responsible for handling the business logic and managing data storage and retrieval for the CV generation application. Built with Java Spring Boot, it provides a robust and scalable foundation for the application.

### Built With

- [Java Spring Boot](https://spring.io/projects/spring-boot): A powerful and convention-over-configuration-based framework for Java.

## Getting Started

To set up the CV Generator Back-End locally, follow these steps:

### Prerequisites

Make sure you have the following installed:

- [Java](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Spring Boot](https://spring.io/projects/spring-boot)

### Installation

1. Clone the repository:

   ```bash
   git clone https://git.fdmgroup.com/frankfurtpods/CvGenerator/cv-generator-backend-new.git

1. Navigate to the project directory:
```bash
cd cv-generator-backend
```

2. Update the application.properties file with your H2 database configuration:

```bash
# Server configuration
server.port=8088

# h2 configuration
spring.datasource.url=jdbc:h2:mem:cv-generator-api
spring.datasource.username=sa
spring.datasource.password=
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# JPA configuration
spring.jpa.show-sql=true
spring.jpa.properties.format_sql=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
spring.jpa.properties.hibernate.hbm2ddl.import_files=minMaxNumberInput.sql, streamSpecifics.sql, import.sql
```

3. Build and run the project:
```bash
./mvnw spring-boot:run
```
The back-end server will start on the default port (usually 8088).

## Usage
The CV Generator Back-End exposes API endpoints for handling user data and CV generation. Ensure the back-end is running, and refer to the API Documentation for details on available endpoints.

```bash
# Sample API endpoint to retrieve user data
GET http://localhost:8080//api/v1/cv-template/{id}
```

## API Documentation
The API documentation is available at /api-docs after starting the server. It provides details about the available endpoints, request/response formats, and authentication requirements.

## Roadmap
Implement user registration and authentication
Add endpoint for CV generation
Implement data validation and error handling
Add support for user profile customization
Enhance security features (e.g., HTTPS, OAuth)
See the open issues for a full list of proposed features and known issues.

## Contributing
Contributions to the CV Generator Back-End are welcome. Follow these steps to contribute:

1. Fork the Project
2. Create your Feature Branch (git checkout -b feature/AmazingFeature)
3. Commit your Changes (git commit -m 'Add some AmazingFeature')
4. Push to the Branch (git push origin feature/AmazingFeature)
5. Open a Pull Request

## License
Distributed under the MIT License. See LICENSE.txt for more information.

## Contact

Project Link: https://git.fdmgroup.com/frankfurtpods/CvGenerator/cv-generator-backend-new.git

