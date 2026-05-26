package Project;

import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JPanel {

    public UserDashboard(CardLayout card, JPanel container){

        setLayout(new BorderLayout());

        JLabel lbl=new JLabel("USER DASHBOARD",SwingConstants.CENTER);
        lbl.setFont(new Font("Arial",Font.BOLD,30));

        JButton logout=new JButton("Logout");
        logout.addActionListener(e->card.show(container,"login"));

        add(lbl,BorderLayout.CENTER);
        add(logout,BorderLayout.SOUTH);
    }

	public UserDashboard(String string) {
		// TODO Auto-generated constructor stub
	}
}
