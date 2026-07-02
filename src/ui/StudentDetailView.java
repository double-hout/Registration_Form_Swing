package ui;

import model.Students;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class StudentDetailView extends JDialog {

    public StudentDetailView(JFrame parent, Students s){
        super(parent, "Student Detail", true);
        setLayout(new BorderLayout(15, 15));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel photo = new JLabel();
        photo.setPreferredSize(new Dimension(160, 160));
        photo.setHorizontalAlignment(JLabel.CENTER);
        photo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        if(s.getPhotoPath() != null && !s.getPhotoPath().isEmpty()){
            File f = new File(Students.FOLDER_PHOTO_PATH + s.getPhotoPath());
            if(f.exists()){
                ImageIcon icon = new ImageIcon(new ImageIcon(f.getAbsolutePath())
                        .getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH));
                photo.setIcon(icon);
            }
        }

        JPanel info = new JPanel(new GridLayout(0, 2, 8, 6));
        info.add(boldLabel("Student ID:")); info.add(new JLabel(s.getId()));
        info.add(boldLabel("Name:")); info.add(new JLabel(s.getName()));
        info.add(boldLabel("Gender:")); info.add(new JLabel(s.getGender()));
        info.add(boldLabel("Date of Birth:")); info.add(new JLabel(s.getDOB()));
        info.add(boldLabel("Phone:")); info.add(new JLabel(s.getPhone()));
        info.add(boldLabel("Email:")); info.add(new JLabel(s.getEmail()));
        info.add(boldLabel("Province:")); info.add(new JLabel(s.getProvince()));
        info.add(boldLabel("Marital Status:")); info.add(new JLabel(s.getMarital()));
        info.add(boldLabel("Major:")); info.add(new JLabel(s.getMajor()));
        info.add(boldLabel("Year Level:")); info.add(new JLabel(s.getYearLevel()));
        info.add(boldLabel("Payment:")); info.add(new JLabel(s.getPayment()));
        info.add(boldLabel("Shift:")); info.add(new JLabel(s.getShift()));

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(closeBtn);

        add(photo, BorderLayout.WEST);
        add(info, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        setSize(500, 420);
        setLocationRelativeTo(parent);
    }

    private JLabel boldLabel(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return l;
    }
}
