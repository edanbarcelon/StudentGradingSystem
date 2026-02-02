public class StudentGradingSystem {
    public static void main(String[] args) {

        Student student = new Student("25-3293", "John Edan Salundaguit");
        Subject subject = new Subject("CC3", "Intermediate Programming");

        student.enroll();
        subject.register();

        System.out.println(student.getIdentity() + "\n" + subject.getIdentity());
    }
}