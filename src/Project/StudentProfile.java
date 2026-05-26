package Project;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class StudentProfile extends JPanel {

    JLabel photo;

    public StudentProfile(CardLayout card, JPanel container){

        setLayout(new BorderLayout());

        // TOP BAR
        JButton back = new JButton("← Back");
        add(back,BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel(new GridBagLayout());
        add(center,BorderLayout.CENTER);

        JPanel box = new JPanel(null);
        box.setPreferredSize(new Dimension(400,350));
        box.setBackground(Color.WHITE);
        center.add(box);

        JLabel title = new JLabel("Student Profile");
        title.setFont(new Font("Segoe UI",Font.BOLD,20));
        title.setBounds(20,20,200,30);
        box.add(title);

        photo = new JLabel();
        photo.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        photo.setBounds(120,70,150,150);
        box.add(photo);

        JButton upload = new JButton("Upload Photo");
        upload.setBounds(120,240,150,35);
        box.add(upload);

        upload.addActionListener(e->chooseImage());

        back.addActionListener(e->card.show(container,"student"));
    }

    void chooseImage(){
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if(result == JFileChooser.APPROVE_OPTION){

            File file = chooser.getSelectedFile();

            ImageIcon icon = new ImageIcon(file.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(
                    150,150,Image.SCALE_SMOOTH);

            photo.setIcon(new ImageIcon(img));
        }
    }
}
