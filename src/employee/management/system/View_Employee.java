package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.sql.*;

public class View_Employee extends JFrame {

    JTable table;

    View_Employee() {

        table = new JTable();

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(table));

        setSize(800, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}