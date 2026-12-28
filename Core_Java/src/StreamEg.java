import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEg {
    public String xyz ="Hello World";
    record Employee(String name , String department,double Salary){}
    public static void FindEarning()    {

        List<Employee> employees = List.of(
                new Employee("Amit","IT",8000),
                new Employee("Amit1","IT",8001),
                new Employee("Amit2","IT",8002),
                new Employee("Amit","HR",8000),
                new Employee("Amit1","HR",8001),
                new Employee("Amit2","HR",8002)
        );

        //Average salaru per department
        Map<String,Double> avgsalary =
                employees.stream().collect(Collectors.groupingBy(Employee::department,Collectors.averagingDouble(Employee::Salary)));

        Stream<Employee> aboveaveragesalary = employees.stream()
                .filter(emp -> emp.Salary() > avgsalary.get(emp.department()));
        aboveaveragesalary.forEach(System.out::println);


    }
}
