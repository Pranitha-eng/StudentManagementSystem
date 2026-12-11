
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentGUI extends JFrame {

    private final Color NAVY = new Color(25, 35, 75);
    private final Color BLUE = new Color(55, 105, 220);
    private final Color PURPLE = new Color(125, 75, 210);
    private final Color BG = new Color(240, 244, 252);
    private final Color WHITE = Color.WHITE;

    JTextField idField, nameField, ageField, genderField;
    JTextField departmentField, emailField, marksField, gradeField;

    JTable table;
    DefaultTableModel model;

    StudentDAO dao = new StudentDAO();

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(1150, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Manage your student records easily");
        subtitle.setForeground(new Color(205, 215, 245));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // FORM PANEL
        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 225, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel formTitle = new JLabel("Student Details");
        formTitle.setFont(new Font("Arial", Font.BOLD, 20));
        formTitle.setForeground(NAVY);

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        departmentField = new JTextField();
        emailField = new JTextField();
        marksField = new JTextField();
        gradeField = new JTextField();

        JPanel fields = new JPanel(new GridLayout(8, 2, 10, 13));
        fields.setBackground(WHITE);

        addField(fields, "Student ID", idField);
        addField(fields, "Student Name", nameField);
        addField(fields, "Age", ageField);
        addField(fields, "Gender", genderField);
        addField(fields, "Department", departmentField);
        addField(fields, "Email", emailField);
        addField(fields, "Marks", marksField);
        addField(fields, "Grade", gradeField);

        JPanel formContent = new JPanel(new BorderLayout(0, 20));
        formContent.setBackground(WHITE);
        formContent.add(formTitle, BorderLayout.NORTH);
        formContent.add(fields, BorderLayout.CENTER);

        // ACTION BUTTONS
        JPanel actions = new JPanel(new GridLayout(3, 2, 10, 12));
        actions.setBackground(WHITE);

        JButton addButton = createButton("Add Student", BLUE);
        JButton viewButton = createButton("View Students", PURPLE);
        JButton searchButton = createButton("Search Student", NAVY);
        JButton updateButton = createButton("Update Student",
            new Color(20, 150, 115));
        JButton deleteButton = createButton("Delete Student",
            new Color(210, 65, 75));
        JButton clearButton = createButton("Clear Fields",
            new Color(100, 110, 130));

        actions.add(addButton);
        actions.add(viewButton);
        actions.add(searchButton);
        actions.add(updateButton);
        actions.add(deleteButton);
        actions.add(clearButton);

        JPanel leftPanel = new JPanel(new BorderLayout(0, 20));
        leftPanel.setBackground(BG);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));
        leftPanel.setPreferredSize(new Dimension(390, 0));

        leftPanel.add(formContent, BorderLayout.CENTER);
        leftPanel.add(actions, BorderLayout.SOUTH);

        // TABLE PANEL
        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Age", "Gender",
                "Department", "Email", "Marks", "Grade"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(210, 225, 255));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(230, 235, 245));

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JLabel tableTitle = new JLabel("Student Records");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 20));
        tableTitle.setForeground(NAVY);
        tableTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(WHITE);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 225, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        rightPanel.add(tableTitle, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(BG);
        content.add(leftPanel, BorderLayout.WEST);

        JPanel tableContainer = new JPanel(new BorderLayout());
        tableContainer.setBackground(BG);
        tableContainer.setBorder(BorderFactory.createEmptyBorder(
            20, 10, 20, 20
        ));
        tableContainer.add(rightPanel, BorderLayout.CENTER);

        content.add(tableContainer, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addStudent());
        viewButton.addActionListener(e -> viewStudents());
        searchButton.addActionListener(e -> searchStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearFields());

        // SELECT TABLE ROW TO FILL FORM
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() &&
                table.getSelectedRow() != -1) {

                int r = table.getSelectedRow();

                idField.setText(model.getValueAt(r, 0).toString());
                nameField.setText(model.getValueAt(r, 1).toString());
                ageField.setText(model.getValueAt(r, 2).toString());
                genderField.setText(model.getValueAt(r, 3).toString());
                departmentField.setText(model.getValueAt(r, 4).toString());
                emailField.setText(model.getValueAt(r, 5).toString());
                marksField.setText(model.getValueAt(r, 6).toString());
                gradeField.setText(model.getValueAt(r, 7).toString());
            }
        });

        setVisible(true);
    
    }

    private void addField(JPanel panel, String label, JTextField field) {

        JLabel text = new JLabel(label);
        text.setForeground(NAVY);
        text.setFont(new Font("Arial", Font.BOLD, 13));

        field.setPreferredSize(new Dimension(160, 32));
        field.setFont(new Font("Arial", Font.PLAIN, 13));

        panel.add(text);
        panel.add(field);
    }

    private JButton createButton(String name, Color color) {

        JButton button = new JButton(name);
        button.setBackground(color);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void addStudent() {

        try {

            Student student = new Student(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                genderField.getText(),
                departmentField.getText(),
                emailField.getText(),
                Double.parseDouble(marksField.getText()),
                gradeField.getText()
            );

            dao.addStudent(student);

            JOptionPane.showMessageDialog(this,
                "Student added successfully!");

            clearFields();
            

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage());
        }
    }

    private void viewStudents() {

        model.setRowCount(0);

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("department"),
                    rs.getString("email"),
                    rs.getDouble("marks"),
                    rs.getString("grade")
                });
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
        }
    }

    private void searchStudent() {

        try {

            int id = Integer.parseInt(idField.getText());
            model.setRowCount(0);

            String sql = "SELECT * FROM students WHERE student_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("gender"),
                            rs.getString("department"),
                            rs.getString("email"),
                            rs.getDouble("marks"),
                            rs.getString("grade")
                        });

                    } else {
                        JOptionPane.showMessageDialog(this,
                            "Student ID not found!");
                    }
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Please enter a valid Student ID.");
        }
    }

    private void updateStudent() {

        try {

            int id = Integer.parseInt(idField.getText());

            dao.updateStudent(
                id,
                emailField.getText(),
                Double.parseDouble(marksField.getText()),
                gradeField.getText()
            );

            JOptionPane.showMessageDialog(this,
                "Student update request completed!");

            clearFields();
            

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {

        try {

            int id = Integer.parseInt(idField.getText());

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                dao.deleteStudent(id);

                clearFields();
                
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Please select a valid Student ID.");
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        departmentField.setText("");
        emailField.setText("");
        marksField.setText("");
        gradeField.setText("");

        table.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new StudentGUI());
    }
}
