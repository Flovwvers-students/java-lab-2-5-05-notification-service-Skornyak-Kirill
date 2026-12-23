package notification;

public final class PushChannel implements NotificationChannel {
    public static final String ID = "Push";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String userId = user.getId();

        if (userId == null || userId.isBlank()) {
            throw new NotificationDeliveryException(
                    "У пользователя " + user.getName() + " отсутствует ID.");
        }

        System.out.println(user.getName() + ", Push — Доставлено (" + userId + "): " + message);
    }
}
