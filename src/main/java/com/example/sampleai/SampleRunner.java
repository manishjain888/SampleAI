package com.example.sampleai;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SampleRunner implements CommandLineRunner {

    private final OpenAiService openAiService;

    public SampleRunner(OpenAiService openAiService) {
        this.openAiService = openAiService;
    }

    @Override
    public void run(String... args) {
        String prompt = args.length > 0
                ? String.join(" ", args)
                : "Write a short friendly message about Spring Boot and Java in 2 sentences.";

        System.out.println("Prompt: " + prompt);
        System.out.println("\nResponse from OpenAI:\n");
        System.out.println(openAiService.sendPrompt(prompt));
    }
}
