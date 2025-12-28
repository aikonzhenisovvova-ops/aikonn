public abstract class Human {

    protected int age;
    protected String name;
    protected boolean employed;

    public Human(int age, String name, boolean employed) {
        this.age = age;
        this.name = name;
        this.employed = employed;
    }

    public void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Employed: " + employed);
    }


    public abstract void getRole();


    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isEmployed() { return employed; }
    public void setEmployed(boolean employed) { this.employed = employed; }
}
