import java.util.List;
import java.util.Set;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        User anna = new User(
                "user-anna", "Анна", "anna@example.com", null,
                Set.of(EmailChannel.ID, SmsChannel.ID));
        User boris = new User(
                "user-boris", "Борис", "boris@example.com", "+7-900-123-45-67",
                Set.of(SmsChannel.ID, PushChannel.ID));

        List<User> users = List.of(anna, boris);
        EmailChannel email = new EmailChannel();
        SmsChannel sms = new SmsChannel();
        PushChannel push = new PushChannel();
        NotificationService service = new NotificationService();

        service.broadcast(
                users,
                new ClassroomChangeNotification("304"),
                List.of(email, sms));
        service.broadcast(
                users,
                new DeadlineReminderNotification("Лабораторная № 5", "13 ноября"),
                List.of(email, sms, push));
    }
}
