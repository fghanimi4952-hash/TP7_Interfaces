package tp7.notification;

public class SMSNotification implements Notification {
    private String sender;

    public SMSNotification(String sender) {
        this.sender = sender;
    }

    @Override
    public void send(String recipient, String message) {
        System.out.printf("[SMS] From: %s To: %s — %s%n", sender, recipient, message);
    }

    @Override
    public int getPriority() { return 2; }

    @Override
    public String getType() { return "SMS"; }
}

