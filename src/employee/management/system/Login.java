package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField tusername;
    JPasswordField tpassword;

    Login() {

        setLayout(null);

        JLabel user = new JLabel("Username");
        user.setBounds(40, 20, 100, 30);
        add(user);

        tusername = new JTextField();
        tusername.setBounds(150, 20, 150, 30);
        add(tusername);

        JLabel pass = new JLabel("Password");
        pass.setBounds(40, 70, 100, 30);
        add(pass);

        tpassword = new JPasswordField();
        tpassword.setBounds(150, 70, 150, 30);
        add(tpassword);

        JButton login = new JButton("LOGIN");
        login.setBounds(150, 120, 150, 30);
        add(login);

        login.addActionListener(e -> {
            try {
                conn c = new conn();

                String query = "SELECT * FROM login WHERE username=? AND password=?";
                PreparedStatement ps = c.connection.prepareStatement(query);

                ps.setString(1, tusername.getText());
                ps.setString(2, String.valueOf(tpassword.getPassword()));

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    setVisible(false);
                    new Main_class();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setSize(400, 250);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}