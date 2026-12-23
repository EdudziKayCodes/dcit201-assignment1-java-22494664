public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Frimpong", "E001", 4000),
            new HourlyEmployee("Yaw Owusu", "E002", 20, 170),
            new CommissionEmployee("Efua Sarpong", "E003", 2000, 15000, 0.05),
            new Intern("Kwame Asante", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[1];
        System.out.printf("Bonus for %s (10%%): GHS %.2f%n",
                chosen.getName(), Payroll.calculateBonus(chosen));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n%n",
                chosen.getName(), Payroll.calculateBonus(chosen, 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
