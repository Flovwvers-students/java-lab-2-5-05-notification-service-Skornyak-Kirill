import java.util.List;
import java.util.Objects;

public final class NotificationService {
    public void broadcast(
            List<User> users,
            Notification notification,
            List<NotificationChannel> channels) {
        Objects.requireNonNull(users, "users");
        Objects.requireNonNull(notification, "notification");
        Objects.requireNonNull(channels, "channels");

        String message = notification.format();
        for (User user : users) {
            for (NotificationChannel channel : channels) {
                if (!user.isNotificationEnabled(channel.id())) {
                    System.out.println("Пропущено: " + channel.id() + " для "
                            + user.getName() + " (канал отключён).");
                    continue;
                }

                try {
                    channel.send(user, message);
                } catch (NotificationDeliveryException exception) {
                    System.out.println("Ошибка доставки " + channel.id() + " "
                            + user.getName() + ": " + exception.getMessage());
                }
            }
        }
    }
}
