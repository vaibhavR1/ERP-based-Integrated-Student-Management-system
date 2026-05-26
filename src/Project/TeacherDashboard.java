package Project;

import javax.swing.*;
import java.awt.*;

public class TeacherDashboard extends JPanel {

    CardLayout innerCard = new CardLayout();
    JPanel content = new JPanel(innerCard);
	private String teacherName;

    public TeacherDashboard(CardLayout card, JPanel container){

        setLayout(new BorderLayout());

        // ===== NAVBAR =====
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(new Color(20,30,60));
        nav.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        JLabel title = new JLabel("Teacher ERP Panel");
        title.setForeground(Color.WHITE);
        nav.add(title,BorderLayout.WEST);

        JButton logout = new JButton("Logout");
        nav.add(logout,BorderLayout.EAST);

        add(nav,BorderLayout.NORTH);

        logout.addActionListener(e->card.show(container,"login"));

        // ===== HOME TILES =====
        content.add(homePanel(),"home");
        content.add(new MarkAttendancePanel(this, teacherName),"attendance");
        content.add(new ManageFeePanel(this, teacherName),"fees");

        add(content,BorderLayout.CENTER);

        innerCard.show(content,"home");
    }

    JPanel homePanel(){

        JPanel panel = new JPanel(new GridLayout(1,2,30,30));
        panel.setBorder(BorderFactory.createEmptyBorder(80,100,80,100));
        panel.setBackground(new Color(240,245,255));

        panel.add(tile("Mark Attendance","📊","attendance"));
        panel.add(tile("Manage Fees","💰","fees"));

        return panel;
    }

    JPanel tile(String text,String icon,String page){

        JPanel tile = new JPanel(new BorderLayout());
        tile.setBackground(new Color(60,90,170));
        tile.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel ic = new JLabel(icon,JLabel.CENTER);
        ic.setFont(new Font("Segoe UI Emoji",Font.PLAIN,50));
        ic.setForeground(Color.WHITE);

        JLabel name = new JLabel(text,JLabel.CENTER);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Segoe UI",Font.BOLD,18));

        tile.add(ic,BorderLayout.CENTER);
        tile.add(name,BorderLayout.SOUTH);

        tile.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent evt){
                innerCard.show(content,page);
            }
        });

        return tile;
    }
    
    public void showHome1(){
        innerCard.show(content,"home");
    }
    
    public void showHome(){
        innerCard.show(content,"home");
    }
}
