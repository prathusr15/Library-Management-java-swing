package library;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Library Management System");
        setSize(600,300);
        setLayout(new FlowLayout());

        JButton addStudent = new JButton("Add Student");
        JButton addBook = new JButton("Add Book");
        JButton issue = new JButton("Issue Book");
        JButton returnB = new JButton("Return Book");
        JButton view = new JButton("View Records");

        add(addStudent);
        add(addBook);
        add(issue);
        add(returnB);
        add(view);

        addStudent.addActionListener(e -> new AddStudent());
        addBook.addActionListener(e -> new AddBook());
        issue.addActionListener(e -> new IssueBook());
        returnB.addActionListener(e -> new ReturnBook());
        view.addActionListener(e -> new ViewRecords());

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
