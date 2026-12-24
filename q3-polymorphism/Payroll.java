
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked " +
                    hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS " +
                    String.format("%.2f", commission.getSalesTotal());
        }

        if (e instanceof Intern) {
            return e.getName() + " receives a fixed amount.";
        }

        return e.getName() + " receives a monthly salary.";
    }
}
