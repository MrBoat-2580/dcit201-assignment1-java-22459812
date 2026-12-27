// Clement Boateng | 22459812 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int atPosition = address.indexOf('@');
        if (atPosition == -1) {
            return false;
        }
        int dotPosition = address.indexOf('.', atPosition + 1);
        return dotPosition != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + getRecipient() + " at " + dateTime;
    }
}
