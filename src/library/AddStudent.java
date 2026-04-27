package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddStudent extends JFrame implements ActionListener {

    JTextField id, name;

    public AddStudent() {
        setTitle("Add Student");
        setLayout(new GridLayout(3,2));
        setSize(300,150);

        id = new JTextField();
        name = new JTextField();

        add(new JLabel("ID")); add(id);
        add(new JLabel("Name")); add(name);

        JButton btn = new JButton("Add");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO students VALUES (?, ?)"
            );

            pst.setInt(1, Integer.parseInt(id.getText()));
            pst.setString(2, name.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Added");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
