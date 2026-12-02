//package com.epam.campus;

/**
 * Main application class to demonstrate dynamic polymorphism with Notifications.
 */
public class App4 {
    public static void main(String[] args) {

        // Demonstrating Dynamic Polymorphism (Upcasting):
        // Parent reference variables pointing to different subclass objects
        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        Notification push = new PushNotification();

        // Calling sendNotification() - Java resolves which method to run AT RUNTIME
        email.sendNotification(); // Output: Sending Email notification
        sms.sendNotification();   // Output: Sending SMS notification
        push.sendNotification();  // Output: Sending Push notification

        System.out.println("-----------------------------------");

        // Demonstrating Polymorphism via method parameter
        System.out.println("Testing polymorphic method invocation:");
        triggerNotification(new EmailNotification());
        triggerNotification(new SMSNotification());
        triggerNotification(new PushNotification());
    }

    /**
     * A polymorphic method that accepts any Notification type.
     * This proves dynamic dispatch since it works for any subclass passed to it.
     */
    public static void triggerNotification(Notification notification) {
        notification.sendNotification();
    }
}

/**
 * Base class Notification representing the general concept of sending a notification.
 */
class Notification {
    public void sendNotification() {
        System.out.println("Sending a generic notification");
    }
}

/**
 * Subclass EmailNotification overriding the sendNotification method.
 */
class EmailNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Sending Email notification");
    }
}

/**
 * Subclass SMSNotification overriding the sendNotification method.
 */
class SMSNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Sending SMS notification");
    }
}

/**
 * Subclass PushNotification overriding the sendNotification method.
 */
class PushNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Sending Push notification");
    }
}