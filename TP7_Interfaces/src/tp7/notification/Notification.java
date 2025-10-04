package tp7.notification;

public interface Notification {
    void send(String recipient, String message);
    int getPriority();
    String getType();
}
