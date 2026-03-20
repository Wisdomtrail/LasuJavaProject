public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Alice", 20, "Computer Science");
        Teacher t1 = new Teacher("Mr John", 40, "Mathematics");

        Person p1 = s1;
        Person p2 = t1;

        p1.displayRole();
        p2.displayRole();
    }
}