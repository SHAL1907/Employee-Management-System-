package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Main_class extends JFrame {

    Main_class() {

        setLayout(null);

        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(250, 30, 400, 30);
        add(heading);

        JButton add = new JButton("Add Employee");
        add.setBounds(250, 100, 150, 40);
        add(add);

        JButton view = new JButton("View Employee");
        view.setBounds(450, 100, 150, 40);
        add(view);

        JButton remove = new JButton("Remove Employee");
        remove.setBounds(250, 180, 150, 40);
        add(remove);

        JButton update = new JButton("Update Employee");
        update.setBounds(450, 180, 150, 40);
        add(update);

        add.addActionListener(e -> {
            new AddEmployee();
            setVisible(false);
        });

        view.addActionListener(e -> {
            new View_Employee();
            setVisible(false);
        });

        remove.addActionListener(e -> {
            new RemoveEmployee();
            setVisible(false);
        });

        update.addActionListener(e -> {
            new View_Employee();
            setVisible(false);
        });

        setSize(800, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Main_class();
    }
}