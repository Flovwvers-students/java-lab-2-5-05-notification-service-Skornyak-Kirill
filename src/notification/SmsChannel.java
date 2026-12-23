package notification;

public final class SmsChannel implements NotificationChannel {
    public static final String ID = "SMS";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String phone = user.getPhone();

        if (phone == null || phone.isBlank()) {
            throw new NotificationDeliveryException(
                    "У пользователя " + user.getName() + " отсутствует номер телефона.");
        }

        System.out.println(user.getName() + ", SMS — Доставлено (" + phone + "): " + message);
    }
}
