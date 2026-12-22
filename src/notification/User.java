package notification;

import java.util.Objects;
import java.util.Set;

public final class User {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final Set<String> allowedChannels;

    public User(String id, String name, String email, String phone, Set<String> allowedChannels) {
        this.id = id;
        this.name = requireText(name, "Имя");
        this.email = email;
        this.phone = phone;
        this.allowedChannels = Set.copyOf(
                Objects.requireNonNull(allowedChannels, "allowedChannels"));
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isNotificationEnabled(String channelId) {
        return channelId != null && allowedChannels.contains(channelId);
    }

    private static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName);

        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не должен быть пустым.");
        }

        return value;
    }
}
