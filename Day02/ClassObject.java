class Student {

    String name;
    char section;
    int semester;

    void showInfo() {
        System.out.println("Name: " + this.name + ", Section: " + this.section + ", Semester: " + this.semester);
    }
}
class Teacher {

    String name;
    char salary;
    int subject;

    void showInfo() {
        System.out.println("Name: " + this.name + ", Salary: " + this.salary + ", Subject: " + this.subject);
    }
}

public class ClassObject {
    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "Dhanush";
        student1.section = 'A';
        student1.semester = 4;

        Teacher teacher1 = new Teacher();
        teacher1.name = "Mr. Sharma";
        teacher1.salary = 'H';
        teacher1.subject = 101;

        student1.showInfo();
        teacher1.showInfo();
    }
}