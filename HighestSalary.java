
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class HighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("John", 70000),
            new Employee("David", 90000),
            new Employee("Smith", 80000)
        );

        Employee highest = employees.stream()
                            .max(Comparator.comparingDouble(e -> e.salary))
                            .orElse(null);

                            System.out.println(highest.name);

       employees.sort(
                        Comparator.comparingDouble((Employee e) -> e.salary)
                        .reversed()
                        .thenComparing(e -> e.name));
    
                
    }
}
