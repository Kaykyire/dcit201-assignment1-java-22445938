
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 3: Polymorphism

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String id,
            double baseSalary, double salesTotal,
            double commissionRate) {
        super(name, id, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }

    public double getSalesTotal() {
        return salesTotal;
    }
}
