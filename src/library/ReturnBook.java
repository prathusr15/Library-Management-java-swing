package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class ReturnBook extends JFrame implements ActionListener {

    JTextField bookId;

    public ReturnBook() {
        setTitle("Return Book");
        setLayout(new GridLayout(2,2));
        setSize(300,150);

        bookId = new JTextField();
        add(new JLabel("Book ID")); add(bookId);

        JButton btn = new JButton("Return");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "UPDATE transactions SET return_date=?, status='Returned' WHERE book_id=? AND status='Issued'"
            );

            pst.setDate(1, Date.valueOf(LocalDate.now()));
            pst.setInt(2, Integer.parseInt(bookId.getText()));
            pst.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET status='Available' WHERE id=?"
            );
            update.setInt(1, Integer.parseInt(bookId.getText()));
            update.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Returned");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
