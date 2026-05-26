package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class MarkAttendancePanel extends JPanel {

    JComboBox<String> studentBox;
    JComboBox<String> subjectBox;
    JComboBox<String> statusBox;

    private TeacherDashboard dashboard;
    private String teacherName;

    public MarkAttendancePanel(TeacherDashboard dashboard, String teacherName){

        this.dashboard = dashboard;
        this.teacherName = teacherName;

        setLayout(new GridBagLayout());
        setBackground(new Color(230,240,255));

        JPanel box = new JPanel(new GridLayout(6,2,10,10));
        box.setPreferredSize(new Dimension(400,300));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // ===== Student =====
        box.add(new JLabel("Select Student"));
        studentBox = new JComboBox<>(getStudents());
        box.add(studentBox);

        // ===== Subject =====
        box.add(new JLabel("Select Subject"));
        subjectBox = new JComboBox<>(new String[]{"Java","DBMS","Math"});
        box.add(subjectBox);

        // ===== Status =====
        box.add(new JLabel("Status"));
        statusBox = new JComboBox<>(new String[]{"Present","Absent"});
        box.add(statusBox);

        // ===== Buttons =====
        JButton save = new JButton("Mark Attendance");
        JButton backBtn = new JButton("⬅ Back to Home");

        box.add(save);
        box.add(backBtn);

        add(box);

        // Save Attendance
        save.addActionListener(e -> saveAttendance());

        // Back to Dashboard Home
        backBtn.addActionListener(e -> dashboard.showHome());
    }

    // ===== Dummy Student List =====
    String[] getStudents(){
        return new String[]{"Vikash","Rohit","Aman"};
    }

    // ===== Save Attendance =====
    void saveAttendance(){

        Connection con = null;
        PreparedStatement ps = null;

        try{
            con = DBConnection.getConnection();

            ps = con.prepareStatement(
                "INSERT INTO attendance(student_name,subject,teacher_name,date,status) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, studentBox.getSelectedItem().toString());
            ps.setString(2, subjectBox.getSelectedItem().toString());
            ps.setString(3, teacherName);
            ps.setDate(4, Date.valueOf(LocalDate.now()));
            ps.setString(5, statusBox.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"✅ Attendance Marked Successfully!");

        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,"❌ Error: "+ex.getMessage());
        }
        finally{
            try{
                if(ps!=null) ps.close();
                if(con!=null) con.close();
            }catch(Exception e){}
        }
    }
}