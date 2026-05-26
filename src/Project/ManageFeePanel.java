package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class ManageFeePanel extends JPanel {

    private TeacherDashboard dashboard;
    private String teacherName;

    public ManageFeePanel(TeacherDashboard dashboard, String teacherName){

        this.dashboard = dashboard;
        this.teacherName = teacherName;

        setLayout(new GridLayout(6,2,10,10));
        setBorder(BorderFactory.createEmptyBorder(50,200,50,200));

        JComboBox<String> student = new JComboBox<>(new String[]{"Vikash","Rohit","Aman"});
        JTextField total = new JTextField();
        JTextField paid = new JTextField();

        JButton save = new JButton("Save Fee");
        JButton backBtn = new JButton("⬅ Back to Home");

        add(new JLabel("Student")); 
        add(student);

        add(new JLabel("Total Fee")); 
        add(total);

        add(new JLabel("Paid Amount")); 
        add(paid);

        add(save);
        add(backBtn);

        // ===== SAVE BUTTON =====
        save.addActionListener(e -> {

            Connection con = null;
            PreparedStatement ps = null;

            try{
                int totalFee = Integer.parseInt(total.getText());
                int paidAmount = Integer.parseInt(paid.getText());
                int remaining = totalFee - paidAmount;

                con = DBConnection.getConnection();

                ps = con.prepareStatement(
                    "INSERT INTO fees(student_name,total_fee,paid,remaining,teacher_name,date) VALUES(?,?,?,?,?,?)"
                );

                ps.setString(1, student.getSelectedItem().toString());
                ps.setInt(2, totalFee);
                ps.setInt(3, paidAmount);
                ps.setInt(4, remaining);
                ps.setString(5, teacherName);
                ps.setDate(6, Date.valueOf(LocalDate.now()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,"✅ Fee Saved Successfully!");

                total.setText("");
                paid.setText("");

            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(this,"❌ Enter valid numbers!");
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(this,"❌ Error: " + ex.getMessage());
            }
            finally{
                try{
                    if(ps!=null) ps.close();
                    if(con!=null) con.close();
                }catch(Exception ex){}
            }
        });

        // ===== BACK BUTTON =====
        backBtn.addActionListener(e -> dashboard.showHome());
    }
}