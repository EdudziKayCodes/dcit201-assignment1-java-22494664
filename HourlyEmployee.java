public class HourlyEmployee extends Employee {

    private static final double NORMAL_HOURS = 160;
    private static final double OVERTIME_FACTOR = 1.5;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // no monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double normal = Math.min(hoursWorked, NORMAL_HOURS);
        double overtime = Math.max(hoursWorked - NORMAL_HOURS, 0);
        return normal * hourlyRate + overtime * hourlyRate * OVERTIME_FACTOR;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
