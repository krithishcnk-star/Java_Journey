
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("EMAIL");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
        System.out.println("Message: " + message);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phone = s.phone;
        this.limit = s.limit;
    }

    void send() {
        String shortMessage = message;

        // Truncate message if it exceeds the limit
        if (message.length() > limit) {
            shortMessage = message.substring(0, limit);
        }

        System.out.println("SMS");
        System.out.println("Phone: " + phone);
        System.out.println("Message: " + shortMessage);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("PUSH NOTIFICATION");
        System.out.println("Recipient: " + recipient);
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}

class Service {
    public static void main(String args[]) {

        String msg = "Your order has been successfully delivered";

        // Creating original notifications
        EmailNotification e = new EmailNotification(
            "user@gmail.com", msg, "Order Update", true
        );

        SMSNotification s = new SMSNotification(
            "User", msg, "9876543210", 20
        );

        PushNotification p = new PushNotification(
            "User", msg, "DEV101", "High"
        );

        System.out.println("ORIGINAL NOTIFICATIONS");

        e.send();
        System.out.println();

        s.send();
        System.out.println();

        p.send();
        System.out.println();

        // Creating copies of previous notifications
        EmailNotification eCopy = new EmailNotification(e);
        SMSNotification sCopy = new SMSNotification(s);
        PushNotification pCopy = new PushNotification(p);

        System.out.println("COPIED NOTIFICATIONS");

        eCopy.send();
        System.out.println();

        sCopy.send();
        System.out.println();

        pCopy.send();
    }
}
