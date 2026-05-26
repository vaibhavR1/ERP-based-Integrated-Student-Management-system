package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JPanel {

    JTextField user;
    JPasswordField pass;

    public LoginPage(CardLayout card, JPanel container){

        setLayout(new GridLayout(1,2));

        JPanel left=new JPanel(new GridBagLayout());
        left.setBackground(new Color(240,242,250));
        add(left);

        JPanel box=new JPanel(null);
        box.setPreferredSize(new Dimension(380,350));
        box.setBackground(Color.WHITE);
        left.add(box);

        JLabel title=new JLabel("Login Account");
        title.setFont(new Font("Segoe UI",Font.BOLD,18));
        title.setBounds(20,20,300,30);
        box.add(title);

        user=input(box,"Username",90);

        pass=new JPasswordField();
        pass.setBorder(BorderFactory.createTitledBorder("Password"));
        pass.setBounds(20,150,320,40);
        box.add(pass);

        JButton login=new JButton("Login");
        login.setBounds(220,260,120,35);
        box.add(login);

        JButton back=new JButton("Register");
        back.setBounds(20,260,120,30);
        box.add(back);

        back.addActionListener(e->card.show(container,"register"));
        login.addActionListener(e->login(card,container));

        // ===== RIGHT IMAGE PANEL SAME =====
        JLabel img = new JLabel();
        img.setHorizontalAlignment(JLabel.CENTER);

        ImageIcon icon = new ImageIcon(
                getClass().getResource("/Project/img/book.jpg")
        );

        Image scaled = icon.getImage().getScaledInstance(
                600,600,Image.SCALE_SMOOTH);

        img.setIcon(new ImageIcon(scaled));

        add(img);
    }

    JTextField input(JPanel p,String t,int y){
        JTextField f=new JTextField();
        f.setBorder(BorderFactory.createTitledBorder(t));
        f.setBounds(20,y,320,40);
        p.add(f);
        return f;
    }

    // ===== LOGIN LOGIC ONLY =====
    void login(CardLayout card, JPanel container){

        String u=user.getText();
        String p=String.valueOf(pass.getPassword());

        try{
            Connection con=DBConnection.getConnection();

            // STUDENT CHECK
            PreparedStatement ps1=con.prepareStatement(
                    "SELECT * FROM students WHERE username=? AND password=?"
            );
            ps1.setString(1,u);
            ps1.setString(2,p);

            ResultSet rs1=ps1.executeQuery();

            if(rs1.next()){
                JOptionPane.showMessageDialog(this,"Welcome Student");
                card.show(container,"student");
                return;
            }

            // TEACHER CHECK
            PreparedStatement ps2=con.prepareStatement(
                    "SELECT * FROM teachers WHERE username=? AND password=?"
            );
            ps2.setString(1,u);
            ps2.setString(2,p);

            ResultSet rs2=ps2.executeQuery();

            if(rs2.next()){
                JOptionPane.showMessageDialog(this,"Welcome Teacher");
                card.show(container,"teacher");
                return;
            }

            JOptionPane.showMessageDialog(this,"Invalid Login");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    }
