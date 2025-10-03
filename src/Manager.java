public class Manager extends Employee {
    private double baseSalary;
    private double bonus;

    public Manager(String name, int employeeId, String position, double baseSalary, double bonus) {
        super(name, employeeId, position);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}