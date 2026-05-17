# FixLink Service

A simple Spring Boot service that transforms X (Twitter) and Bluesky links into their embed-friendly versions, similar to FxEmbed. This ensures that when these links are shared on platforms like Discord or Telegram, they display rich previews (videos, polls, etc.) correctly.

## Overview

The service provides a single endpoint that replaces domains in social media URLs:
- `twitter.com` -> `fxtwitter.com`
- `x.com` -> `fixupx.com`
- `bsky.app` -> `fxbsky.app`

## Features

- **X/Twitter Support**: Automatically converts links to `fxtwitter.com` or `fixupx.com`.
- **Bluesky Support**: Converts links to `fxbsky.app`.
- **OpenAPI Integration**: Interactive API documentation via Swagger UI.

## How to Access Swagger UI

Once the application is running, you can access the public API documentation at:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

This interface allows you to test the `/fix` endpoint directly from your browser.

## Usage

### API Endpoint

**GET `/fix`**

**Parameters:**
- `url` (required): The original URL you want to transform.

### Example Request

Using `curl`:
```bash
curl "http://localhost:8080/fix?url=https://x.com/elonmusk/status/123456789"
```

**Response:**
`https://fixupx.com/elonmusk/status/123456789`

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven (installed on your system)

### Build and Run

1. **Build the project:**
   ```bash
   mvn clean package
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

The service will start on `http://localhost:8080` by default.

## Project Structure

- `src/main/kotlin/org/sanchir/fixlink/service/LinkFixerService.kt`: Core logic for URL transformation.
- `src/main/kotlin/org/sanchir/fixlink/controller/LinkFixerController.kt`: REST controller with OpenAPI annotations.
- `src/main/kotlin/org/sanchir/fixlink/FixLinkApplication.kt`: Main entry point.
