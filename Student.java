public class Student {
    private String Id;
    private String name;
    private String major;
    private double gpa;

    public Student(String Id, String name, String major, double gpa) {
        this.Id = Id;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }
    public void displayInfo() {
        System.out.println("Student: " + Id);
        System.out.println("name: " + name);
        System.out.println("subject: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println("---------------------------");
    }
}