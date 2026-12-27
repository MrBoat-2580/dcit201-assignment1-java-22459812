// Clement Boateng | 22459812 | Question 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!validDigits(phoneNumber, 10)) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (!validDigits(pin, 4)) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private boolean validDigits(String text, int length) {
        if (text == null) {
            return false;
        }
        if (text.length() != length) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char digit = text.charAt(i);
            if (digit < '0' || digit > '9') {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }

        balance = balance + amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (!Double.isFinite(amount)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) {
            return false;
        }
        if (to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {
            return to.deposit(amount);
        }
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            return false;
        }
        if (!validDigits(newPin, 4)) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        String firstThree = phoneNumber.substring(0, 3);
        String lastThree = phoneNumber.substring(7);
        return firstThree + "****" + lastThree;
    }

    @Override
    public String toString() {
        String formattedBalance = String.format("%.2f", balance);
        return ownerName + " (" + getMaskedPhone() + "): GHS " + formattedBalance;
    }
}
