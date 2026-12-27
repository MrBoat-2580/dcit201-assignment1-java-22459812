// Clement Boateng | 22459812 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0240000567", "Lecture starts at 9 AM."));
        service.add(new EmailNotification("student@example.com", "Your results are ready."));
        service.add(new PushNotification("tok_12345678", "New announcement."));
        service.add(new SmsNotification("12345", "Invalid phone number test."));

        String longMessage = "Dear students, please remember to check the student portal "
                + "for updates about the examination timetable, classroom changes, "
                + "submission deadlines, and important announcements from the department.";

        service.add(new SmsNotification("0200000789", longMessage));

        double totalCost = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", totalCost));

        service.scheduleAll("2027-01-05 09:00");
    }
}
