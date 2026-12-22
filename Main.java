// Interface: defines the contract every notification type must follow
interface Notification {
    void send(String message);
}

// Concrete implementations (method overriding)
class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Push Notification: " + message);
    }
}

// Factory class with a static factory method
class NotificationFactory {
    public static Notification createNotification(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }
        switch (type.trim().toUpperCase()) {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            case "PUSH":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Runtime polymorphism: the reference type is Notification,
        // the actual object (and send() behaviour) is decided at runtime.
        Notification email = NotificationFactory.createNotification("EMAIL");
        email.send("Welcome to our application!");

        Notification sms = NotificationFactory.createNotification("SMS");
        sms.send("Your OTP is 123456");

        Notification push = NotificationFactory.createNotification("PUSH");
        push.send("You have a new notification!");
    }
}
