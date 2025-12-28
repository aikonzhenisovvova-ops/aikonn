public class Main {
    public static void main(String[] args) {


        Employee employee = new Employee(30, "Ayau", true, "IT", 500000f);


        Human studentHuman = new Student(20, "Moldir", false,
                "AITU", 3.2f, "MT2504");


        Istudy studentInterface = new Student(19, "Aruzhan", false,
                "SDU", 3.8f, "ST2501");

        employee.showInfo();
        employee.getRole();
        employee.work();
        employee.study();
        System.out.println("Salary: " + employee.getSalary());

        System.out.println();

        studentHuman.showInfo();
        studentHuman.getRole();

        System.out.println();

        studentInterface.study();
        studentInterface.showUniversity();

        System.out.println("Employees count: " + Employee.employeeCounter);
    }
}
