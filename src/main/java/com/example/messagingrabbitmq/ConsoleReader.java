package com.example.messagingrabbitmq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleReader implements CommandLineRunner {

    private final RabbitTemplate rabbitTemplate;

    public ConsoleReader(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Chat via RabbitMQ ===");
        System.out.println("Type a message and press Enter to send.");
        System.out.println("Type 'exit' to quit.");

        while (true) {
            String line = scanner.nextLine();
            if ("exit".equalsIgnoreCase(line)) {
                break;
            }
            rabbitTemplate.convertAndSend(MessagingRabbitmqApplication.EXCHANGE_NAME, "", line);
            System.out.println("Sent: " + line);
        }

        System.out.println("Bye!");
        System.exit(0);
    }
}