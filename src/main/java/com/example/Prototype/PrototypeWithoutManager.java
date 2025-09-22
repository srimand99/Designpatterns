
package com.example.Prototype;

import java.util.ArrayList;
import java.util.List;

class EmailDocument implements DocumentPrototype {
    private String subject;
    private String sender;
    private List<String> attachments;

    public EmailDocument(String subject, String sender) {
        this.subject = subject;
        this.sender = sender;
        this.attachments = new ArrayList<>();
    }

    // Copy constructor for deep copy
    private EmailDocument(EmailDocument original) {
        this.subject = original.subject;
        this.sender = original.sender;
        this.attachments = new ArrayList<>(original.attachments);
    }

    @Override
    public DocumentPrototype clone() {
        return new EmailDocument(this);
    }

    public void addAttachment(String attachment) {
        attachments.add(attachment);
    }

    @Override
    public void display() {
        System.out.println("Email: " + subject + " | From: " + sender + " | Attachments: " + attachments);
    }
}

// Main class
public class PrototypeWithoutManager {
    public static void main(String[] args) {
        // Create a template
        EmailDocument templateEmail = new EmailDocument("Template Email", "noreply@company.com");

        // Clone directly from template
        EmailDocument email1 = (EmailDocument) templateEmail.clone();
        email1.addAttachment("budget.xlsx");
        email1.display();

        EmailDocument email2 = (EmailDocument) templateEmail.clone();
        email2.addAttachment("meeting_notes.pdf");
        email2.display();

        // Clones are independent
        System.out.println("Template Email attachments: ");
        templateEmail.display();
    }
}