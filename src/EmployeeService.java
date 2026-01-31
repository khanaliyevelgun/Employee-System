import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
//PR ucun
public class EmployeeService {
     List<Employee> employees1 = new ArrayList<>();
    HashMap<Integer,Employee> employees2=new HashMap<>();

    public void addEmployee(Employee employee){
        if (employees2.containsKey(employee.getId())){
            throw new RuntimeException("Employee with this id exists");
        }
        employees1.add(employee);
        employees2.put(employee.getId(), employee);
    }
    public void removeEmployee(Integer id){
        if (!employees2.containsKey(id)){
            throw new RuntimeException("Employee with this id does not exist");
        }
        for (int i = 0; i < employees1.size(); i++) {
            if (employees1.get(i).getId().equals(id)){
               employees1.remove(i);
               break;
            }
        }
        employees2.remove(id);
    }
    public List<Employee> showAllEmployees(){
        return employees1;
    }
    public List<Employee> sortEmployeesByName(){
        Comparator<Employee> nameComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };
        Collections.sort(employees1,nameComparator);
        return employees1;
    }
    public List<Employee> sortEmployeesBySalary(){
        Comparator<Employee> salaryComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return (o1.getSalary().compareTo(o2.getSalary()));
            }
        };
        Collections.sort(employees1,salaryComparator);
        return employees1;
    }
    public List<Employee> sortEmployeesByDepartmentAndName(){
        Comparator<Employee> departmentComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getDepartment().compareTo(o2.getDepartment());
            }
        };
        Comparator<Employee> nameComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };
        Comparator<Employee> nameDepartmentComparator = departmentComparator.thenComparing(nameComparator);
        Collections.sort(employees1,nameDepartmentComparator);
        return employees1;
    }
    public Optional<Employee> searchEmployeeById(Integer id){
        Predicate<Employee> filterById = new Predicate<Employee>() {
            @Override
            public boolean test(Employee employee) {
                return employee.getId().equals(id);
            }
        };
        return employees1.stream().filter(filterById).findFirst();
    }
    public List<Employee> searchEmployeeByName(String name){
        Predicate<Employee> filterByName = new Predicate<Employee>() {
            @Override
            public boolean test(Employee employee) {
                return employee.getName().contains(name);
            }
        };
        return employees1.stream().filter(filterByName).toList();

    }

    public Double calculateAverageSalary(){
        Function<Employee,Double> getSalary = new Function<Employee, Double>() {
            @Override
            public Double apply(Employee employee) {
                return employee.getSalary();
            }
        };
        ToDoubleFunction<Double> toDouble = new ToDoubleFunction<Double>() {
            @Override
            public double applyAsDouble(Double value) {
                return value;
            }
        };
        return employees1.stream().map(getSalary).mapToDouble(toDouble).average().orElse(0.0);
    }
    public Double findHighestSalary(){
        Function<Employee,Double> getSalary = new Function<Employee, Double>() {
            @Override
            public Double apply(Employee employee) {
                return employee.getSalary();
            }
        };
        Comparator<Double> salaryComparator = new Comparator<Double>() {
            @Override
            public int compare(Double o1, Double o2) {
                return o1.compareTo(o2);
            }
        };
        return employees1.stream().map(getSalary).max(salaryComparator).orElse(0.0);
    }
    public List<Double> findTop3Salary(){
        Function<Employee,Double> getSalary = new Function<Employee, Double>() {
            @Override
            public Double apply(Employee employee) {
                return employee.getSalary();
            }
        };
        Comparator<Double> salaryComparator = new Comparator<Double>() {
            @Override
            public int compare(Double o1, Double o2) {
                return o2.compareTo(o1);
            }
        };
        return employees1.stream().map(getSalary).sorted(salaryComparator).limit(3).toList();

    }


}
