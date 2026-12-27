// Clement Boateng | 22459812 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet sender = new MoMoWallet("Desmond", "0534974973", "1234");
        MoMoWallet receiver = new MoMoWallet("Kofi Boateng", "0247985730", "5678");

        System.out.println("Valid deposit: " + sender.deposit(7000));
        System.out.println("Invalid deposit: " + sender.deposit(0));
        System.out.println("Wrong PIN: " + sender.withdraw(1000, "0000"));
        System.out.println("Valid withdrawal: " + sender.withdraw(1000, "1234"));
        System.out.println("Valid transfer: " + sender.transfer(receiver, 500, "1234"));
        System.out.println("Insufficient balance: " + sender.withdraw(5501, "1234"));
        System.out.println("Daily limit exceeded: " + sender.withdraw(3501, "1234"));
        System.out.println("Self transfer: " + sender.transfer(sender, 100, "1234"));
        System.out.println("Null receiver: " + sender.transfer(null, 100, "1234"));
        System.out.println("Invalid new PIN: " + sender.changePin("1234", "12"));
        System.out.println("PIN changed: " + sender.changePin("1234", "4321"));
        System.out.println("Old PIN rejected: " + sender.withdraw(100, "1234"));
        System.out.println("New PIN accepted: " + sender.withdraw(100, "4321"));

        try {
            new MoMoWallet("Test", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(sender);
        System.out.println(receiver);
        System.out.println("Sender transactions: " + sender.getTransactionCount());
        System.out.println("Receiver transactions: " + receiver.getTransactionCount());
    }
}
