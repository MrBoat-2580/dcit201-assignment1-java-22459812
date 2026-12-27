// Clement Boateng | 22459812 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification notification = notifications.get(i);
            System.out.println(notification.send());
            if (notification.isValidRecipient()) {
                total = total + notification.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (int i = 0; i < notifications.size(); i++) {
            Notification notification = notifications.get(i);
            if (notification.isValidRecipient()) {
                if (notification instanceof Schedulable scheduled) {
                    System.out.println(scheduled.schedule(dateTime));
                }
            }
        }
    }
}
