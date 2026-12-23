package notification;

public final class EmailChannel implements NotificationChannel {
    public static final String ID = "Email";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String email = user.getEmail();

        if (email == null || email.isBlank()) {
            throw new NotificationDeliveryException(
                    "У пользователя " + user.getName() + " отсутствует email.");
        }

        System.out.println(user.getName() + ", Email — Доставлено (" + email + "): " + message);
    }
}
