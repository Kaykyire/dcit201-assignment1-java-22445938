
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
                new Employee("Kofi Mensah", "ST001", 5000),
                new HourlyEmployee("Ama Boateng", "ST002", 25, 180),
                new CommissionEmployee("Yaw Asante", "ST003",
                        2000, 10000, 0.05),
                new Intern("Esi Owusu", "ST004")
        };

        System.out.println("STAFF PAYROLL");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTOTAL PAYROLL: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("10%% BONUS: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% BONUS: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
