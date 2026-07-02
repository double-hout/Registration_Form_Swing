package ui;

import dao.DAOStudent;
import model.Students;
import perform.ActionForm;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.io.File;

public class StudentForm extends JFrame {

    private JLabel header_form, s_id, s_name, s_gender, s_date, s_phone, s_email,
            s_pro, s_marital, s_major, s_year, personal_info, academic_info,
            s_payment, s_shift, photoPreview;
    private JTextField id, name, date, phone, email, search;
    private JRadioButton male, female, single, married, other;
    private JCheckBox paid, noPaid, sls, morning, afternoon, evening;
    private JComboBox<String> province, major, yearL;
    private JButton insertBtn, updateBtn, delBtn, clearBtn, exitBtn, searchBtn, viewBtn, sortBtn, uploadBtn;
    private JTable table;
    private DefaultTableModel tableModel;
    private ButtonGroup gpGender, gpMarital, gpPayment, gpShift;

    DAOStudent dao = new DAOStudent();

    private String currentPhotoPath = "";

    private final Font mini_font = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color c_mini_font = new Color(60, 60, 60);
    private final Font sub_head = new Font("Segoe UI", Font.BOLD, 18);
    private final Color c_head = new Color(30, 100, 200);
    private final Color accent_color = new Color(70, 130, 180);
    private final Color field_bg = new Color(250, 250, 252);

    public StudentForm() {
        setTitle("Student Registration Form");
        ImageIcon title_logo = new ImageIcon(getClass().getResource("/icons/logo_title.png"));
        setIconImage(title_logo.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 15));
        body.setBackground(new Color(242, 245, 250));
        body.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        body.add(buildInputForm(), BorderLayout.NORTH);
        body.add(buildRecordsPanel(), BorderLayout.CENTER);

        JScrollPane mainScroll = new JScrollPane(body);
        mainScroll.setBorder(null);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);// speed scroll
        add(mainScroll, BorderLayout.CENTER);

        add(buildFooter(), BorderLayout.SOUTH);

        setSize(1100, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            dao.showTable(tableModel);
            updateNextId();
        } catch (Exception e) {
            e.printStackTrace();
        }

        new ActionForm(this);
        setVisible(true);
    }

    public void updateNextId() {
        try {
            id.setText(String.valueOf(dao.getNextId())); // take id from db to textfield ui
            id.setEditable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JPanel buildHeader() {
        JPanel head = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        header_form = new JLabel("Student Registration Form");
        header_form.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header_form.setForeground(Color.white);
        JLabel iconH1 = new JLabel(scaledIcon("/icons/logo_header.png", 36, 36));
        JLabel iconH2 = new JLabel(scaledIcon("/icons/logo_header1.png", 36, 36));
        head.setBackground(new Color(40, 60, 160));
        head.add(iconH1);
        head.add(iconH2);
        head.add(header_form);
        return head;
    }

    private JPanel buildInputForm() {
        JPanel input_form = new JPanel(new BorderLayout(0, 15));
        input_form.setOpaque(false);//remove color background default
        input_form.add(buildPersonalField(), BorderLayout.NORTH);
        input_form.add(buildAcademicField(), BorderLayout.CENTER);
        return input_form;
    }

    private JPanel buildPersonalField() {
        JPanel personal_field = new JPanel(new BorderLayout(0, 10));
        personal_field.setBackground(Color.WHITE);
        personal_field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JPanel per_info = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        per_info.setOpaque(false);
        personal_info = new JLabel("PERSONAL INFORMATION");
        personal_info.setFont(sub_head);
        personal_info.setForeground(c_head);
        per_info.add(personal_info);

        JPanel input_per = new JPanel(new GridLayout(0, 3, 15, 12));
        input_per.setOpaque(false);
        
        s_id = label("Student ID");
        s_name = label("Full name");
        s_gender = label("Gender");
        id = field();
        name = field();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        styleRadio(male);
        styleRadio(female);
        gpGender = new ButtonGroup();
        gpGender.add(male);
        gpGender.add(female);
        JPanel gen_ch = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        gen_ch.setOpaque(false);
        gen_ch.add(male);
        gen_ch.add(female);

        input_per.add(s_id);
        input_per.add(s_name);
        input_per.add(s_gender);
        input_per.add(id);
        input_per.add(name);
        input_per.add(gen_ch);

        s_date = label("Date of Birth (YYYY-MM-DD)");
        s_phone = label("Phone Number");
        s_email = label("Email Address");
        date = field();
        phone = field();
        email = field();
        input_per.add(s_date);
        input_per.add(s_phone);
        input_per.add(s_email);
        input_per.add(date);
        input_per.add(phone);
        input_per.add(email);

        s_pro = label("Province");
        s_marital = label("Marital Status");
        input_per.add(s_pro);
        input_per.add(s_marital);
        input_per.add(new JLabel());

        province = new JComboBox<>(Students.PROVINCE);
        styleCombo(province);
        single = new JRadioButton("Single");
        married = new JRadioButton("Married");
        other = new JRadioButton("Other");
        styleRadio(single);
        styleRadio(married);
        styleRadio(other);
        gpMarital = new ButtonGroup();
        gpMarital.add(single);
        gpMarital.add(married);
        gpMarital.add(other);
        JPanel marital_ch = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        marital_ch.setOpaque(false);
        marital_ch.add(single);
        marital_ch.add(married);
        marital_ch.add(other);
        input_per.add(province);
        input_per.add(marital_ch);
        input_per.add(new JLabel());

        JPanel photoBox = new JPanel(new BorderLayout(10, 10));
        photoBox.setOpaque(false);
        photoBox.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)), "Photo", 0, 0, mini_font, Color.GRAY));
        photoPreview = new JLabel();
        photoPreview.setHorizontalAlignment(JLabel.CENTER);
        photoPreview.setPreferredSize(new Dimension(130, 130));
        photoPreview.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 2));
        photoPreview.setIcon(scaledIcon("/icons/add_image.png", 60, 60));
        uploadBtn = styledActionButton("/icons/Uplaod_btn.png", "Upload Photo", new Color(100, 149, 237));
        uploadBtn.addActionListener(this::onUploadPhoto);
        photoBox.add(photoPreview, BorderLayout.CENTER);
        photoBox.add(uploadBtn, BorderLayout.SOUTH);

        JPanel personalWrap = new JPanel(new BorderLayout(20, 0));
        personalWrap.setOpaque(false);
        personalWrap.add(input_per, BorderLayout.CENTER);
        personalWrap.add(photoBox, BorderLayout.EAST);

        applyMiniFont(s_id, s_name, s_gender, s_date, s_phone, s_email, s_pro, s_marital);
        personal_field.add(per_info, BorderLayout.NORTH);
        personal_field.add(personalWrap, BorderLayout.CENTER);
        return personal_field;
    }

    private JPanel buildAcademicField() {
        JPanel acd_field = new JPanel(new BorderLayout(0, 10));
        acd_field.setBackground(Color.WHITE);
        acd_field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JPanel academic = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        academic.setOpaque(false);
        academic_info = new JLabel("ACADEMIC INFORMATION");
        academic_info.setFont(sub_head);
        academic_info.setForeground(c_head);
        academic.add(academic_info);

        JPanel input_acd = new JPanel(new GridLayout(0, 2, 15, 12));
        input_acd.setOpaque(false);
        major = new JComboBox<>(Students.MAJOR);
        yearL = new JComboBox<>(new String[]{"1st", "2nd", "3rd", "4th"});
        styleCombo(major);
        styleCombo(yearL);
        s_major = label("Major");
        s_year = label("Year Level");
        input_acd.add(s_major);
        input_acd.add(s_year);
        input_acd.add(major);
        input_acd.add(yearL);

        s_payment = label("Payment Status");
        paid = new JCheckBox("Paid");
        noPaid = new JCheckBox("Not Paid");
        sls = new JCheckBox("Scholarship");
        gpPayment = new ButtonGroup();
        gpPayment.add(paid);
        gpPayment.add(noPaid);
        gpPayment.add(sls);
        JPanel paymentRow = checkRow(paid, noPaid, sls);

        s_shift = label("Shift");
        morning = new JCheckBox("Morning");
        afternoon = new JCheckBox("Afternoon");
        evening = new JCheckBox("Evening");
        gpShift = new ButtonGroup();
        gpShift.add(morning);
        gpShift.add(afternoon);
        gpShift.add(evening);
        JPanel shiftRow = checkRow(morning, afternoon, evening);

        input_acd.add(s_payment);
        input_acd.add(s_shift);
        input_acd.add(paymentRow);
        input_acd.add(shiftRow);

        applyMiniFont(s_major, s_year, s_payment, s_shift);

        acd_field.add(academic, BorderLayout.NORTH);
        acd_field.add(input_acd, BorderLayout.CENTER);
        return acd_field;
    }

    private JPanel checkRow(JCheckBox... boxes) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        row.setOpaque(false);
        for (JCheckBox c : boxes) {
            c.setFont(mini_font);
            c.setForeground(c_mini_font);
            c.setFocusPainted(false);
            c.setOpaque(false);
            row.add(c);
        }
        return row;
    }

    private JPanel buildRecordsPanel() {
        JPanel recordCard = new JPanel(new BorderLayout(0, 15));
        recordCard.setBackground(Color.WHITE);
        recordCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        // --- SEARCH BAR SECTION ---
        JPanel searchSection = new JPanel(new BorderLayout(10, 10));
        searchSection.setOpaque(false);
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);
        
        JLabel l_search = new JLabel("Search by name:");
        l_search.setFont(new Font("Segoe UI", Font.BOLD, 14));
        l_search.setForeground(c_head);
        
        search = field();
        search.setColumns(25);
        searchBtn = styledActionButton("/icons/search_btn.png", "Search Now", new Color(100, 149, 237));
        searchBtn.addActionListener(this::onSearch);
        search.addActionListener(this::onSearch);
        
        searchPanel.add(l_search);
        searchPanel.add(search);
        searchPanel.add(searchBtn);
        searchSection.add(searchPanel, BorderLayout.CENTER);

        // --- RECORDS TABLE SECTION ---
        JPanel tableSection = new JPanel(new BorderLayout(0, 10));
        tableSection.setOpaque(false);
        
        JPanel sub_record = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sub_record.setOpaque(false);
        JLabel s_record = new JLabel("RECORDS");
        s_record.setFont(sub_head);
        s_record.setForeground(c_head);
        sub_record.add(s_record);

        String[] cols = {"ID", "Name", "Gender", "DOB", "Phone", "Email", "Province", "Major", "Year", "Marital", "Payment", "Shift"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(mini_font);
        table.setSelectionBackground(new Color(204, 228, 247));
        table.setGridColor(new Color(235, 235, 235));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(30, 100, 200));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 35));

        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(1000, 300));
        sp.getVerticalScrollBar().setUnitIncrement(16);
        sp.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        sp.getViewport().setBackground(Color.WHITE);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) onRowSelected();
        });

        tableSection.add(sub_record, BorderLayout.NORTH);
        tableSection.add(sp, BorderLayout.CENTER);

        recordCard.add(searchSection, BorderLayout.NORTH);
        recordCard.add(tableSection, BorderLayout.CENTER);
        return recordCard;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        footer.setBackground(new Color(238, 240, 245));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 222, 226)));

        viewBtn = coloredBtn("View Detail", "/icons/view_btn.png", new Color(90, 90, 220));
        insertBtn = coloredBtn("Insert", "/icons/add_btn.png", new Color(46, 160, 90));
        sortBtn = coloredBtn("Sort", "/icons/sort_btn.png", new Color(160, 120, 30));
        updateBtn = coloredBtn("Update", "/icons/update_btn.png", new Color(30, 130, 200));
        delBtn = coloredBtn("Delete", "/icons/delete_btn.png", new Color(200, 60, 60));
        clearBtn = coloredBtn("Clear", "/icons/clear_btn.png", new Color(120, 120, 120));
        exitBtn = coloredBtn("Exit", "/icons/exit_btn.png", new Color(60, 60, 60));

        footer.add(viewBtn);
        footer.add(insertBtn);
        footer.add(sortBtn);
        footer.add(updateBtn);
        footer.add(delBtn);
        footer.add(clearBtn);
        footer.add(exitBtn);
        return footer;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(mini_font);
        l.setForeground(c_mini_font);
        return l;
    }

    private JTextField field() {
        JTextField f = new JTextField();
        f.setFont(mini_font);
        f.setForeground(c_mini_font);
        f.setBackground(field_bg);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        return f;
    }

    private void styleRadio(JRadioButton r) {
        r.setFont(mini_font);
        r.setForeground(c_mini_font);
        r.setFocusPainted(false);
        r.setOpaque(false);
    }

    private void styleCombo(JComboBox<String> c) {
        c.setFont(mini_font);
        c.setForeground(c_mini_font);
        c.setBackground(field_bg);
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
    }

    private void applyMiniFont(JLabel... labels) {
        for (JLabel l : labels) {
            l.setFont(mini_font);
            l.setForeground(c_mini_font);
        }
    }

    private ImageIcon scaledIcon(String path, int w, int h) {
        ImageIcon icon = new ImageIcon(getClass().getResource(path));
        return new ImageIcon(icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }

    private JButton styledActionButton(String iconPath, String text, Color bg) {
        JButton b = new JButton(text, scaledIcon(iconPath, 18, 18)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color draw = getModel().isRollover() ? bg.darker() : bg;
                g2.setColor(draw);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));
        b.setPreferredSize(new Dimension(140, 35));
        return b;
    }

    private JButton coloredBtn(String text, String iconPath, Color bg) {
        JButton b = new JButton(text, scaledIcon(iconPath, 18, 18)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color draw = getModel().isRollover() ? bg.darker() : bg;
                g2.setColor(draw);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(bg);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(120, 40));
        return b;
    }

    private void onUploadPhoto(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select student photo");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selected = chooser.getSelectedFile();
            try {
                File destFolder = new File(Students.FOLDER_PHOTO_PATH);
                if (!destFolder.exists()) destFolder.mkdirs();
                String fileName = System.currentTimeMillis() + "_" + selected.getName();
                File dest = new File(destFolder, fileName);
                java.nio.file.Files.copy(selected.toPath(), dest.toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                currentPhotoPath = fileName;
                ImageIcon preview = new ImageIcon(new ImageIcon(dest.getAbsolutePath())
                        .getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH));
                photoPreview.setIcon(preview);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not save photo: " + ex.getMessage());
            }
        }
    }

    private void onSearch(ActionEvent e) {
        try {
            String query = search.getText().trim();
            if (query.isEmpty()) {
                dao.showTable(tableModel);
            } else {
                dao.searchByName(tableModel, query);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Search failed: " + ex.getMessage());
        }
    }

    private void onRowSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        id.setText(str(table.getValueAt(row, 0)));
        id.setEditable(false);
        name.setText(str(table.getValueAt(row, 1)));
        String gender = str(table.getValueAt(row, 2));
        male.setSelected("Male".equalsIgnoreCase(gender));
        female.setSelected("Female".equalsIgnoreCase(gender));
        date.setText(str(table.getValueAt(row, 3)));
        phone.setText(str(table.getValueAt(row, 4)));
        email.setText(str(table.getValueAt(row, 5)));
        province.setSelectedItem(str(table.getValueAt(row, 6)));
        major.setSelectedItem(str(table.getValueAt(row, 7)));
        yearL.setSelectedItem(str(table.getValueAt(row, 8)));
        String marital = str(table.getValueAt(row, 9));
        single.setSelected("Single".equalsIgnoreCase(marital));
        married.setSelected("Married".equalsIgnoreCase(marital));
        other.setSelected("Other".equalsIgnoreCase(marital));
        String payment = str(table.getValueAt(row, 10));
        paid.setSelected("Paid".equalsIgnoreCase(payment));
        noPaid.setSelected("Not Paid".equalsIgnoreCase(payment));
        sls.setSelected("Scholarship".equalsIgnoreCase(payment));
        String shift = str(table.getValueAt(row, 11));
        morning.setSelected("Morning".equalsIgnoreCase(shift));
        afternoon.setSelected("Afternoon".equalsIgnoreCase(shift));
        evening.setSelected("Evening".equalsIgnoreCase(shift));
    }

    private String str(Object o) {
        return o == null ? "" : o.toString();
    }

    public JTextField getIdField() { return id; }
    public JTextField getNameField() { return name; }
    public JTextField getDateField() { return date; }
    public JTextField getPhoneField() { return phone; }
    public JTextField getEmailField() { return email; }
    public JTextField getSearchField() { return search; }
    public JRadioButton getMale() { return male; }
    public JRadioButton getFemale() { return female; }
    public JRadioButton getSingle() { return single; }
    public JRadioButton getMarried() { return married; }
    public JRadioButton getOther() { return other; }
    public JCheckBox getPaid() { return paid; }
    public JCheckBox getNoPaid() { return noPaid; }
    public JCheckBox getSls() { return sls; }
    public JCheckBox getMorning() { return morning; }
    public JCheckBox getAfternoon() { return afternoon; }
    public JCheckBox getEvening() { return evening; }
    public JComboBox<String> getProvince() { return province; }
    public JComboBox<String> getMajor() { return major; }
    public JComboBox<String> getYearL() { return yearL; }
    public ButtonGroup getGpGender() { return gpGender; }
    public ButtonGroup getGpMarital() { return gpMarital; }
    public ButtonGroup getGpPayment() { return gpPayment; }
    public ButtonGroup getGpShift() { return gpShift; }
    public JButton getInsertBtn() { return insertBtn; }
    public JButton getUpdateBtn() { return updateBtn; }
    public JButton getDelBtn() { return delBtn; }
    public JButton getClearBtn() { return clearBtn; }
    public JButton getExitBtn() { return exitBtn; }
    public JButton getViewBtn() { return viewBtn; }
    public JButton getSortBtn() { return sortBtn; }
    public JTable getTable() { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public DAOStudent getDao() { return dao; }
    public String getCurrentPhotoPath() { return currentPhotoPath; }
    public void setCurrentPhotoPath(String path) { this.currentPhotoPath = path; }
    public JLabel getPhotoPreview() { return photoPreview; }
}
