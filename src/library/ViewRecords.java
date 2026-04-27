package library;

import javax.swing.*;
import java.sql.*;

public class ViewRecords extends JFrame {

    JTextArea area;

    public ViewRecords() {
        setTitle("Transactions");
        setSize(500,300);

        area = new JTextArea();
        add(new JScrollPane(area));

        load();
        setVisible(true);
    }

    void load() {
        try (Connection con = DBConnection.getConnection()) {

            ResultSet rs = con.createStatement().executeQuery(
                "SELECT * FROM transactions"
            );

            while (rs.next()) {
                area.append(
                    "ID: " + rs.getInt("id") +
                    " | Student: " + rs.getInt("student_id") +
                    " | Book: " + rs.getInt("book_id") +
                    " | Issue: " + rs.getDate("issue_date") +
                    " | Return: " + rs.getDate("return_date") +
                    " | Status: " + rs.getString("status") + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
