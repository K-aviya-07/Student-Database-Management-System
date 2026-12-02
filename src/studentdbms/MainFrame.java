package studentdbms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MainFrame extends JFrame {

    JLabel lblTitle;

    JLabel lblId;
    JLabel lblName;
    JLabel lblDept;

    JLabel lblSearchDelete;

    JTextField txtId;
    JTextField txtName;
    JTextField txtDept;

    JTextField txtSearchDeleteId;

    JButton btnAdd;
    JButton btnUpdate;
    JButton btnSearch;
    JButton btnDelete;
    JButton btnClear;

    public MainFrame() {

        setTitle("Student Management System");

        setSize(600, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(0, 2, 10, 10));

        lblTitle = new JLabel(
                "STUDENT MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        lblId = new JLabel("Student ID");
        lblName = new JLabel("Student Name");
        lblDept = new JLabel("Department");

        lblSearchDelete = new JLabel("Search/Delete ID");

        txtId = new JTextField();
        txtName = new JTextField();
        txtDept = new JTextField();

        txtSearchDeleteId = new JTextField();

        btnAdd = new JButton("ADD");
        btnUpdate = new JButton("UPDATE");
        btnSearch = new JButton("SEARCH");
        btnDelete = new JButton("DELETE");
        btnClear = new JButton("CLEAR");

        add(lblId);
        add(txtId);

        add(lblName);
        add(txtName);

        add(lblDept);
        add(txtDept);

        add(btnAdd);
        add(btnUpdate);

        add(lblSearchDelete);
        add(txtSearchDeleteId);

        add(btnSearch);
        add(btnDelete);
        add(btnClear);
        
        add(new JLabel(""));
        add(new JLabel("Result"));

        btnAdd.addActionListener(e -> addStudent());

        btnUpdate.addActionListener(e -> updateStudent());

        btnSearch.addActionListener(e -> searchStudent());

        btnDelete.addActionListener(e -> deleteStudent());
        
        btnClear.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private boolean validateFields() {

        if (txtId.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student ID cannot be empty");

            return false;
        }

        if (txtName.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Name cannot be empty");

            return false;
        }

        if (txtDept.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Department cannot be empty");

            return false;
        }

        try {

            Integer.parseInt(txtId.getText());

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must be numeric");

            return false;
        }

        return true;
    }

    private void addStudent() {

        if (!validateFields())
            return;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "INSERT INTO STUDENTS VALUES(?,?,?)");

            ps.setInt(
                    1,
                    Integer.parseInt(txtId.getText()));

            ps.setString(
                    2,
                    txtName.getText());

            ps.setString(
                    3,
                    txtDept.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Student Added Successfully");
            clearFields();
            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
        
    }

    private void updateStudent() {

        if (!validateFields())
            return;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "UPDATE STUDENTS SET NAME=?,DEPT=? WHERE ID=?");

            ps.setString(
                    1,
                    txtName.getText());

            ps.setString(
                    2,
                    txtDept.getText());

            ps.setInt(
                    3,
                    Integer.parseInt(txtId.getText()));

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Updated Successfully");
            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Not Found");
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
        clearFields();
    }

   private void searchStudent() {

    if(txtSearchDeleteId.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Enter Student ID");

        return;
    }

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(
                "SELECT * FROM STUDENTS WHERE ID=?");

        ps.setInt(
                1,
                Integer.parseInt(
                        txtSearchDeleteId.getText()));

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            txtId.setText(
                    String.valueOf(
                            rs.getInt("ID")));

            txtName.setText(
                    rs.getString("NAME"));

            txtDept.setText(
                    rs.getString("DEPT"));

            JOptionPane.showMessageDialog(
                    this,
                    "Student Found");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Not Found");

           clearFields();
            
        }

        con.close();

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage());
    }
   
}
    private void deleteStudent() {

        if (txtSearchDeleteId.getText()
                .trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter Student ID");

            return;
        }

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "DELETE FROM STUDENTS WHERE ID=?");

            ps.setInt(
                    1,
                    Integer.parseInt(
                            txtSearchDeleteId.getText()));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(
                    null, "Student Deleted Successfully");
                
            } else {
                 JOptionPane.showMessageDialog(
                    null, "Student Not Found");
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
        clearFields();
    }
    private void clearFields() {

    txtId.setText("");
    txtName.setText("");
    txtDept.setText("");
    txtSearchDeleteId.setText("");

    txtId.requestFocus();
}
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new MainFrame();
        });
    }
}