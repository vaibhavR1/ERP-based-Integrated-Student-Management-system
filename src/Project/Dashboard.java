package Project;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JPanel {

    public Dashboard(String role,CardLayout card,JPanel container){

        setLayout(new BorderLayout());

        JLabel msg=new JLabel("Welcome "+role+" Dashboard",JLabel.CENTER);
        msg.setFont(new Font("Segoe UI",Font.BOLD,28));
        add(msg,BorderLayout.CENTER);

        JButton logout=new JButton("Logout");
        logout.addActionListener(e->card.show(container,"login"));
        add(logout,BorderLayout.SOUTH);
    }
}
