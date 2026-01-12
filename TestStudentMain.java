public class TestStudentMain {
    public static void main(String[] args) {

        Student s1 = new Student("075", "Nitiphum", "computer", 3.45);
        Student s2 = new Student("076", "Remi", "computer", 3.78);
        s1.displayInfo();
        s2.displayInfo();

        Student[] students = new Student[2];
        students[0] = s1; 
        students[1] = s2;

        System.out.println();
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }
}