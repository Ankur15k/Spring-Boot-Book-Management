# Spring Boot Book REST API

A RESTful Book Management application built using **Spring Boot**. The project provides CRUD APIs for managing books and supports image upload functionality using `MultipartFile`.

## Features

- Get all books
- Get a single book by ID
- Add a new book
- Update book details
- Delete a book
- Upload book images
- JPEG image validation
- RESTful API responses using `ResponseEntity`
- HTTP status code handling

## Technologies Used

- Java
- Spring Boot
- Spring Web / REST API
- Spring MVC
- Spring `ResponseEntity`
- Spring `MultipartFile`
- Maven

## Architecture

```text
Client
   ↓
REST Controller
   ↓
Service Layer
   ↓
Repository / Persistence
   ↓
Database
```

File upload follows a separate flow:

```text
Client
   ↓
FileUploadController
   ↓
FileUploadHelper
   ↓
static/image
```

## API Endpoints

### Get All Books

```http
GET /books
```

Returns all books.

### Get Book By ID

```http
GET /books/{id}
```

Returns a specific book using its ID.

### Add Book

```http
POST /books
```

Accepts book details in the request body.

### Update Book

```http
PUT /books/{bookId}
```

Updates an existing book.

### Delete Book

```http
DELETE /books/{bookId}
```

Deletes a book using its ID.

### Upload Image

```http
POST /upload-file
```

Uploads an image using `multipart/form-data`.

The application:

- Checks whether the file is empty
- Allows only `image/jpeg`
- Stores the uploaded file in the configured image directory
- Returns the generated image URL when upload is successful

## Example Image Upload Response

```text
http://localhost:8080/image/example.jpg
```

## Project Structure

```text
src/main/java/com/api/book/bootrestbook
├── controllers
│   ├── BookController.java
│   ├── FileUploadController.java
│   └── helper
│       └── FileUploadHelper.java
├── entities
│   └── Book.java
└── services
    └── BookService.java
```

## Getting Started

### Prerequisites

- Java JDK
- Maven
- IDE such as IntelliJ IDEA

### Run the Application

Clone the repository:

```bash
git clone <your-repository-url>
```

Navigate to the project directory:

```bash
cd bootrestbook
```

Run the application:

```bash
mvn spring-boot:run
```

The application will be available at:

```text
http://localhost:8080
```

## Concepts Demonstrated

- RESTful API development
- Spring Boot Controllers
- `@RestController`
- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- `@PathVariable`
- `@RequestBody`
- `@RequestParam`
- `ResponseEntity`
- HTTP status codes
- Multipart file upload
- Spring dependency injection
- Service layer architecture
- File handling using Java NIO

## Author

**Ankur Gautam**

GitHub: [@ankur15k](https://github.com/ankur15k)
