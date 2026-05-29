package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash() {

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2 = i1.getImage().getScaledInstance(1170, 650, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 1170, 650);
        add(image);

        setSize(1170, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);

        new javax.swing.Timer(3000, e -> {
            setVisible(false);
            new Login();
        }).start();
    }

    public static void main(String[] args) {
        new Splash();
    }
}