package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterPage extends JPanel {

    JTextField name,user;
    JPasswordField pass;
    CardLayout card;
    JPanel container;

    public RegisterPage(CardLayout card, JPanel container){

        this.card=card;
        this.container=container;

        setLayout(new GridLayout(1,2));

        JPanel left=new JPanel(new GridBagLayout());
        left.setBackground(new Color(240,242,250));
        add(left);

        JPanel box=new JPanel(null);
        box.setPreferredSize(new Dimension(380,350));
        box.setBackground(Color.WHITE);
        left.add(box);

        JLabel title=new JLabel("Create Account");
        title.setFont(new Font("Segoe UI",Font.BOLD,18));
        title.setBounds(20,20,300,30);
        box.add(title);

        name=input(box,"Name",70);
        user=input(box,"Username",130);

        pass=new JPasswordField();
        pass.setBorder(BorderFactory.createTitledBorder("Password"));
        pass.setBounds(20,190,320,40);
        box.add(pass);

        JButton reg=new JButton("Register");
        reg.setBounds(220,260,120,35);
        box.add(reg);

        JButton back=new JButton("Back");
        back.setBounds(20,260,100,30);
        box.add(back);

        reg.addActionListener(e->register());
        back.addActionListener(e->card.show(container,"login"));

        JLabel img=new JLabel();
        img.setHorizontalAlignment(JLabel.CENTER);

        ImageIcon icon=new ImageIcon(
                getClass().getResource("/Project/img/book.jpg")
        );

        Image scaled=icon.getImage().getScaledInstance(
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

    void register(){
        try{
            Connection con=DBConnection.getConnection();

            String sql="INSERT INTO students(name,username,password) VALUES(?,?,?)";
            System.out.println(sql);

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,name.getText());
            ps.setString(2,user.getText());
            ps.setString(3,String.valueOf(pass.getPassword()));

            int rows=ps.executeUpdate();

            System.out.println("Rows Inserted = "+rows);

            JOptionPane.showMessageDialog(this,"Registered!");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    }
