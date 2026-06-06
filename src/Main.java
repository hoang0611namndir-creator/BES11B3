import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FullTimeEmployee fe1 = new FullTimeEmployee(1, "fe1", 10.05);
        FullTimeEmployee fe2 = new FullTimeEmployee(2, "fe2", 15.05);
        PartTimeEmployee pe1 = new PartTimeEmployee(3, "pe1", 4, 1.35);
        PartTimeEmployee pe3 = new PartTimeEmployee(4, "pe2", 6, 1.55);

        List<Employee> list = new ArrayList<Employee>();
        list.add(fe1);list.add(fe2);list.add(pe1); list.add(pe3);
        for (Employee e : list){
            e.showInfo();
        }
        for (Employee e : list){

            System.out.println(e.calculateSalary());
        }

        for (Employee e : list){
            if(e instanceof BonusEligible){
                e.showInfo();
                System.out.println( " has bonus");
            }
            else {
                e.showInfo();
                System.out.println(" no bonus");
            }
        }






    }
}