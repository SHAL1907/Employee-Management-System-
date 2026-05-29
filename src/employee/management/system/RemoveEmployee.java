package employee.management.system;

import javax.swing.*;
import java.sql.PreparedStatement;

public class RemoveEmployee extends JFrame {

    Choice choice;

    RemoveEmployee() {

        setLayout(null);

        choice = new Choice();
        choice.setBounds(100, 50, 150, 30);
        add(choice);

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM employee");
            while (rs.next()) {
                choice.add(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JButton delete = new JButton("Delete");
        delete.setBounds(100, 100, 100, 30);
        add(delete);

        delete.addActionListener(e -> {
            try {
                conn c = new conn();

                String query = "DELETE FROM employee WHERE empId=?";
                PreparedStatement ps = c.connection.prepareStatement(query);

                ps.setString(1, choice.getSelectedItem());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Deleted");

                setVisible(false);
                new Main_class();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setSize(400, 250);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}