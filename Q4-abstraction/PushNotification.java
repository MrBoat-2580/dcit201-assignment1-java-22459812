// Clement Boateng | 22459812 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        if (token == null) {
            return false;
        }
        return token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
