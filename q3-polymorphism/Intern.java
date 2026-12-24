
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 3: Polymorphism

public class Intern extends Employee {

    public Intern(String name, String id) {
        super(name, id, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
