public final class Student extends Human implements Istudy {

    private String university;
    private float gpa;


    private final String studentId;

    public Student(int age, String name, boolean employed,
                   String university, float gpa, String studentId) {
        super(age, name, employed);
        this.university = university;
        this.gpa = gpa;
        this.studentId = studentId;
    }

    @Override
    public void getRole() {
        System.out.println("I am a student.");
    }

    @Override
    public void study() {
        System.out.println(name + " is studying at " + university);
    }

    @Override
    public void showUniversity() {
        System.out.println("University: " + university);
    }


    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }
}

