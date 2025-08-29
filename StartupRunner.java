package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final WebhookService webhookService;

    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Change this depending on whether your roll number is odd/even
        boolean isEven = true; // 🔹 set false if odd

        String finalQuery;
        if (isEven) {
            finalQuery = webhookService.getEvenQuery();
        } else {
            finalQuery = webhookService.getOddQuery();
        }

        System.out.println("Generated SQL Query:");
        System.out.println(finalQuery);

        // Later here you can send POST request to webhook with this query
    }
}
