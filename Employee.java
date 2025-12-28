public class Employee extends Human implements Iwork, Istudy {

    private String department;
    private float salary;

    public static int employeeCounter = 0;

    public Employee(int age, String name, boolean employed,
                    String department, float salary) {
        super(age, name, employed);
        this.department = department;
        this.salary = salary;
        employeeCounter++;
    }

    @Override
    public void getRole() {
        System.out.println("I am an employee.");
    }

    @Override
    public void work() {
        System.out.println(name + " is working in " + department);
    }

    @Override
    public float getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying new skills.");
    }

    @Override
    public void showUniversity() {
        System.out.println("Employee does not have university info.");
    }
}
