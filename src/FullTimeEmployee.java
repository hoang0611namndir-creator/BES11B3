public class FullTimeEmployee extends Employee implements BonusEligible{

    private double baseSalary;

    public FullTimeEmployee(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary*0.1;
    }

    @Override
    double calculateSalary() {
        return baseSalary;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Luong: " + baseSalary);
    }
}
