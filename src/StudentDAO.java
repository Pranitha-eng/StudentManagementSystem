
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students " +
            "(name, age, gender, department, email, marks, grade) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getGender());
            ps.setString(4, student.getDepartment());
            ps.setString(5, student.getEmail());
            ps.setDouble(6, student.getMarks());
            ps.setString(7, student.getGrade());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding student!");
            e.printStackTrace();
        }
    }

public void viewAllStudents() {

    String sql = "SELECT * FROM students";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("student_id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("-------------------------");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void searchStudent(int id) {

    String sql = "SELECT * FROM students WHERE student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n===== STUDENT FOUND =====");
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Marks: " + rs.getDouble("marks"));
                System.out.println("Grade: " + rs.getString("grade"));

            } else {
                System.out.println("Student not found!");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void updateStudent(int id, String email, double marks, String grade) {

    String sql = "UPDATE students SET email = ?, marks = ?, grade = ? WHERE student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);
        ps.setDouble(2, marks);
        ps.setString(3, grade);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
