# sampleAI

A minimal Java + Maven + Spring Boot sample project that sends a sample prompt to the Gemini API and prints the response.

## Prerequisites

- Java 17+
- Maven 3.9+
- A Gemini API key

## Configuration

Set your key before running the app:

```bash
export GEMINI_API_KEY="your-gemini-api-key"
```

Optional model override:

```bash
export GEMINI_MODEL="gemini-3.5-flash"
```

## Run

```bash
mvn spring-boot:run
```

You can also pass a custom prompt as an argument:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments='Write a short poem about Java and Spring'
```

## Notes

The app calls the Gemini `generateContent` REST endpoint using the `x-goog-api-key` header and prints the text returned by the model.
