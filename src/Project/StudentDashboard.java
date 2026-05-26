package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentDashboard extends JPanel {

    CardLayout innerCard = new CardLayout();
    JPanel content = new JPanel(innerCard);
    private String studentName;

    // ✅ IMPORTANT: studentName pass karna zaroori hai
    public StudentDashboard(CardLayout card, JPanel container, String studentName){

        this.studentName = studentName;

        setLayout(new BorderLayout());

        // ===== NAVBAR =====
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(new Color(25,35,85));
        nav.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        JLabel title = new JLabel("Student ERP - Welcome " + studentName);
        title.setForeground(Color.WHITE);
        nav.add(title,BorderLayout.WEST);

        JButton logout = new JButton("Logout");
        nav.add(logout,BorderLayout.EAST);

        add(nav,BorderLayout.NORTH);

        logout.addActionListener(e->card.show(container,"login"));

        // ===== PAGES =====
        content.add(homePanel(),"home");
        content.add(attendancePanel(),"attendance");
        content.add(feePanel(),"fees");

        add(content,BorderLayout.CENTER);

        innerCard.show(content,"home");
    }

    public void showHome(){
        innerCard.show(content,"home");
    }

    JPanel homePanel(){

        JPanel panel = new JPanel(new GridLayout(1,2,30,30));
        panel.setBorder(BorderFactory.createEmptyBorder(80,100,80,100));
        panel.setBackground(new Color(240,245,255));

        panel.add(tile("My Attendance","📊","attendance"));
        panel.add(tile("My Fees","💰","fees"));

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

    // ===== Attendance Table =====
    JPanel attendancePanel(){
        return createTablePanel(
                "SELECT subject,teacher_name,date,status FROM attendance WHERE student_name=?",
                new String[]{"Subject","Teacher","Date","Status"}
        );
    }

    // ===== Fee Table =====
    JPanel feePanel(){
        return createTablePanel(
                "SELECT total_fee,paid,remaining,teacher_name,date FROM fees WHERE student_name=?",
                new String[]{"Total","Paid","Remaining","Teacher","Date"}
        );
    }

    JPanel createTablePanel(String query,String[] cols){

        JPanel panel = new JPanel(new BorderLayout());

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            // ✅ yaha login wale student ka naam pass ho raha hai
            ps.setString(1, studentName);

            ResultSet rs = ps.executeQuery();

            java.util.Vector<String> columns = new java.util.Vector<>();
            java.util.Vector<java.util.Vector<Object>> data = new java.util.Vector<>();

            for(String c:cols) columns.add(c);

            while(rs.next()){
                java.util.Vector<Object> row = new java.util.Vector<>();
                for(int i=1;i<=cols.length;i++){
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            JTable table = new JTable(data,columns);
            panel.add(new JScrollPane(table),BorderLayout.CENTER);

            JButton backBtn = new JButton("⬅ Back to Home");
            panel.add(backBtn,BorderLayout.SOUTH);

            backBtn.addActionListener(e -> showHome());

            rs.close();
            ps.close();
            con.close();

        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Error: "+e.getMessage());
        }

        return panel;
    }
}