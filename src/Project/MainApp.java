package Project;

import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    CardLayout card = new CardLayout();
    JPanel container = new JPanel(card);

    public MainApp(){

    	container.add(new LoginPage(card,container),"login");
    	container.add(new RegisterPage(card,container),"register");

    	container.add(new StudentDashboard(card,container, getTitle()),"student");
    	container.add(new StudentProfile(card,container),"profile");

    	container.add(new TeacherDashboard(card,container),"teacher");
//
//        container.add(new StudentDashboard(card,container),"student");
//        container.add(new TeacherDashboard(card,container),"teacher");

        add(container);

        card.show(container,"login");

        setSize(1000,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new);
    }
}
