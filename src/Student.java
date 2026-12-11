
public class Student {

    private int studentId;
    private String name;
    private int age;
    private String gender;
    private String department;
    private String email;
    private double marks;
    private String grade;

    public Student(String name, int age, String gender,
                   String department, String email,
                   double marks, String grade) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.email = email;
        this.marks = marks;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }
}
