
package com.opspilot;

import com.opspilot.model.ApplicationService;
import com.opspilot.model.Incident;
import com.opspilot.model.LogEvent;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // Create two application services

        ApplicationService paymentService =
                new ApplicationService(
                        "SVC-001",
                        "Payment Service",
                        "PRODUCTION"
                );

        ApplicationService notificationService =
                new ApplicationService(
                        "SVC-002",
                        "Notification Service",
                        "STAGING"
                );

        // Create three log events

        LogEvent log1 = new LogEvent(
                "LOG-001",
                "SVC-001",
                "INFO",
                "Payment service started successfully",
                LocalDateTime.now()
        );

        LogEvent log2 = new LogEvent(
                "LOG-002",
                "SVC-001",
                "ERROR",
                "Payment database connection failed",
                LocalDateTime.now()
        );

        LogEvent log3 = new LogEvent(
                "LOG-003",
                "SVC-002",
                "WARN",
                "Notification response time is high",
                LocalDateTime.now()
        );

        // Create one incident

        Incident incident = new Incident(
                "INC-001",
                "Payment processing failure",
                "HIGH",
                "OPEN",
                LocalDateTime.now()
        );

        // Print application services

        System.out.println("===== APPLICATION SERVICES =====");

        System.out.println(paymentService);
        System.out.println(notificationService);

        // Print logs

        System.out.println("\n===== LOG EVENTS =====");

        System.out.println(log1);
        System.out.println(log2);
        System.out.println(log3);

        // Print incident

        System.out.println("\n===== INCIDENT =====");

        System.out.println(incident);

        // Update incident status

        incident.updateStatus("INVESTIGATING");

        System.out.println("\n===== UPDATED INCIDENT =====");

        System.out.println(incident);
    }
}
