
class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Demo {

    static void send(Notification obj, String message) {
        obj.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification obj;

        obj = new EmailNotification();
        send(obj, "Welcome to our organization");

        obj = new SMSNotification();
        send(obj, "Your OTP is 123456");

        obj = new PushNotification();
        send(obj, "You have a new notification");
    }
}
