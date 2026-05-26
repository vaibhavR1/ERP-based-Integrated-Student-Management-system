package Project;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JPanel {

    public AdminDashboard(CardLayout card, JPanel container){

        setLayout(new BorderLayout());

        JLabel lbl=new JLabel("ADMIN DASHBOARD",SwingConstants.CENTER);
        lbl.setFont(new Font("Arial",Font.BOLD,30));

        JButton logout=new JButton("Logout");
        logout.addActionListener(e->card.show(container,"login"));

        add(lbl,BorderLayout.CENTER);
        add(logout,BorderLayout.SOUTH);
    }

	public AdminDashboard(String string) {
		// TODO Auto-generated constructor stub
	}
}
