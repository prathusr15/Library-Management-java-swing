package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class IssueBook extends JFrame implements ActionListener {

    JTextField studentId, bookId;

    public IssueBook() {
        setTitle("Issue Book");
        setLayout(new GridLayout(3,2));
        setSize(300,150);

        studentId = new JTextField();
        bookId = new JTextField();

        add(new JLabel("Student ID")); add(studentId);
        add(new JLabel("Book ID")); add(bookId);

        JButton btn = new JButton("Issue");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement check = con.prepareStatement(
                "SELECT status FROM books WHERE id=?"
            );
            check.setInt(1, Integer.parseInt(bookId.getText()));
            ResultSet rs = check.executeQuery();

            if (rs.next() && rs.getString("status").equals("Issued")) {
                JOptionPane.showMessageDialog(this, "Book already issued!");
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO transactions (student_id, book_id, issue_date, status) VALUES (?, ?, ?, 'Issued')"
            );

            pst.setInt(1, Integer.parseInt(studentId.getText()));
            pst.setInt(2, Integer.parseInt(bookId.getText()));
            pst.setDate(3, Date.valueOf(LocalDate.now()));
            pst.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET status='Issued' WHERE id=?"
            );
            update.setInt(1, Integer.parseInt(bookId.getText()));
            update.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Issued");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}