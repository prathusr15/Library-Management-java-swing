package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddBook extends JFrame implements ActionListener {

    JTextField id, name, author;

    public AddBook() {
        setTitle("Add Book");
        setLayout(new GridLayout(4,2));
        setSize(300,200);

        id = new JTextField();
        name = new JTextField();
        author = new JTextField();

        add(new JLabel("ID")); add(id);
        add(new JLabel("Name")); add(name);
        add(new JLabel("Author")); add(author);

        JButton btn = new JButton("Add");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO books VALUES (?, ?, ?, 'Available')"
            );

            pst.setInt(1, Integer.parseInt(id.getText()));
            pst.setString(2, name.getText());
            pst.setString(3, author.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
