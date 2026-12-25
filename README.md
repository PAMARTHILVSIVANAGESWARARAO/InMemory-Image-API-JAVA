# InMemory Image API

# Features

- In-memory image storage using Java ArrayList
- Base64 image encoding and JSON responses
- Layered MVC-style architecture
- Image upload using multipart/form-data
- Browser-based image reconstruction using JavaScript
- No persistent database or server-side image files

## Tech Stack

- Java
- Spring Boot / Spring Web
- Jackson
- HTML, CSS and JavaScript
- Postman

## Architecture




```mermaid
flowchart TD
    A[Client] -->|MultipartFile| B[Controller]
    B --> C[Service]
    C -->|Bytes to Base64| D[ImageModel]
    D --> E[Repository]
    E --> F[ArrayList in JVM Heap]
    E -->|ImageModel| C
    C --> B
    B -->|JSON Response| A
```




## Project Structure

```text
src/main/java/
├── controller/
│   └── ImageController.java
├── service/
│   └── ImageService.java
├── model/
│   └── ImageModel.java
└── repository/
    └── ImageRepository.java
src/main/resources/
└── application.properties
```

## How It Works

1. The controller receives an image as a MultipartFile.
2. The service extracts the binary data using `getBytes()`.
3. Java converts the byte array into a Base64 string.
4. An ImageModel object is created with an ID, name, MIME type and encoded data.
5. The repository stores the object in an ArrayList inside the JVM heap.
6. Spring Boot serializes the object into JSON using Jackson.
7. The browser reconstructs the image using a Base64 data URL.

## Configuration

Add the following to `application.properties`:

```properties
server.port=1206
spring.servlet.multipart.enabled=true
spring.servlet.multipart.file-size-threshold=10MB
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=6MB
```

The multipart threshold is above the accepted request size to keep accepted uploads in memory under standard Spring Boot multipart handling.

## API Endpoints

Base URL: `http://localhost:1206`

| Method | Endpoint           | Description                |
| ------ | ------------------ | -------------------------- |
| POST   | `/images/upload` | Upload an image            |
| GET    | `/images`        | Retrieve all stored images |

### Upload an Image

In Postman, select POST, enter `http://localhost:1206/images/upload`, and choose Body → form-data. Set the key to `image`, change its type to File, select an image and send the request.

Alternatively:

```bash
curl -X POST http://localhost:1206/images/upload \
  -F "image=@profile.png"
```

### Example JSON Response

```json
{
  "id": "unique-image-id",
  "name": "profile.png",
  "type": "image/png",
  "data": "iVBORw0KGgoAAAANSUhEUgAA..."
}
```

The Base64 string above is abbreviated for readability.

### Retrieve Images

```bash
curl http://localhost:1206/images
```

## Image Reconstruction in the Browser

```javascript
async function getImages() {
    const response = await fetch("http://localhost:1206/images");
    const images = await response.json();

    images.forEach(image => {
        const img = document.createElement("img");
        img.src = `data:${image.type};base64,${image.data}`;
        img.alt = image.name;
        document.body.appendChild(img);
    });
}

getImages();
```

For a separate frontend origin, configure CORS in the Spring Boot controller. Restrict allowed origins in production.

## Running Locally

1. Open the Spring Boot project in your IDE.
2. Ensure the Spring Web dependency is installed.
3. Start the Spring Boot application using its main class.
4. Upload an image using Postman.
5. Open the frontend `index.html` to view the images.

## Limitations

- All stored images are lost when the application restarts.
- Base64 encoding is not encryption and increases payload size by approximately 33%.
- Storage capacity depends on available JVM heap memory.
- The basic implementation needs total storage limits, image content validation and authentication before production use.
- The application does not explicitly write image files to disk; operating-system swap, heap dumps and infrastructure buffering are outside this guarantee.

## Use Cases

- Temporary image galleries
- Image previews and prototypes
- Learning binary-to-JSON conversion
- Demonstrating in-memory REST API architecture

## Author

Pamarthi L V Siva Nageswararao
