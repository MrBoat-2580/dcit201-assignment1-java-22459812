// Clement Boateng | 22459812 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 3000),
            new HourlyEmployee("Kofi Boateng", "EMP002", 20, 180),
            new CommissionEmployee("Yaw Osei", "EMP003", 2000, 10000, 0.05),
            new Intern("Abena Owusu", "EMP004")
        };

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Default bonus: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("15 percent bonus: GHS " + Payroll.calculateBonus(staff[0], 15));

        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}
