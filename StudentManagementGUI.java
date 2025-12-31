import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementGUI extends JFrame {

    private StudentManager manager = new StudentManager();

    private JTextField idField, nameField, courseField, searchField;
    private JTable table;
    private DefaultTableModel model;

    public StudentManagementGUI() {

        setTitle("Student Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== TITLE =====
        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        form.add(new JLabel("Student ID"));
        idField = new JTextField();
        form.add(idField);

        form.add(new JLabel("Name"));
        nameField = new JTextField();
        form.add(nameField);

        form.add(new JLabel("Course"));
        courseField = new JTextField();
        form.add(courseField);

        add(form, BorderLayout.WEST);

        // ===== BUTTONS =====
        JPanel buttons = new JPanel(new GridLayout(5, 1, 10, 10));

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");
        JButton viewBtn = new JButton("View All");

        style(addBtn, new Color(76, 175, 80));
        style(updateBtn, new Color(33, 150, 243));
        style(deleteBtn, new Color(244, 67, 54));
        style(clearBtn, new Color(158, 158, 158));
        style(viewBtn, new Color(156, 39, 176));

        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);
        buttons.add(clearBtn);
        buttons.add(viewBtn);

        add(buttons, BorderLayout.EAST);

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{"ID", "Name", "Course"}, 0);
        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== SEARCH =====
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search"));
        searchField = new JTextField(15);
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        style(searchBtn, new Color(96, 125, 139));
        searchPanel.add(searchBtn);
        add(searchPanel, BorderLayout.SOUTH);

        // ===== EVENTS =====
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        clearBtn.addActionListener(e -> clearFields());
        viewBtn.addActionListener(e -> loadTable());
        searchBtn.addActionListener(e -> searchStudent());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                courseField.setText(model.getValueAt(row, 2).toString());
            }
        });

        setVisible(true);
    }

    private void style(JButton btn, Color c) {
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            manager.addStudent(new Student(id, nameField.getText(), courseField.getText()));
            loadTable();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            manager.updateStudent(
                Integer.parseInt(idField.getText()),
                nameField.getText(),
                courseField.getText()
            );
            loadTable();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            manager.deleteStudent(Integer.parseInt(idField.getText()));
            loadTable();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void loadTable() {
        model.setRowCount(0);
        for (Student s : manager.getAllStudents()) {
            model.addRow(new Object[]{s.getId(), s.getName(), s.getCourse()});
        }
    }

    private void searchStudent() {
        String key = searchField.getText().toLowerCase();
        model.setRowCount(0);
        for (Student s : manager.getAllStudents()) {
            if (String.valueOf(s.getId()).contains(key) ||
                s.getName().toLowerCase().contains(key)) {
                model.addRow(new Object[]{s.getId(), s.getName(), s.getCourse()});
            }
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        searchField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentManagementGUI::new);
    }
}

