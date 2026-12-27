// Clement Boateng | 22459812 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " sold GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        }
        return e.getName() + " is on a fixed amount.";
    }
}
