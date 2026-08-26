# sampleAI

A minimal Java + Maven + Spring Boot sample project that sends a sample prompt to the OpenAI Chat Completions API and prints the response.

## Prerequisites

- Java 17+
- Maven 3.9+
- An OpenAI API key

## Configuration

Set your key before running the app:

```bash
export OPENAI_API_KEY="your-openai-api-key"
```

Optional model override:

```bash
export OPENAI_MODEL="gpt-4o-mini"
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

The app calls the OpenAI Chat Completions endpoint using the `Authorization: Bearer <key>` header and prints the first message content returned by the model.
