package perform;

import dao.DAOStudent;
import model.Students;
import ui.StudentDetailView;
import ui.StudentForm;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionForm implements ActionListener {

    private StudentForm form;
    private DAOStudent dao;
    private boolean sortByName = false;

    public ActionForm(StudentForm form) {
        this.form = form;
        this.dao = form.getDao();
        init();
    }

    private void init() {
        form.getInsertBtn().addActionListener(this);
        form.getUpdateBtn().addActionListener(this);
        form.getDelBtn().addActionListener(this);
        form.getClearBtn().addActionListener(this);
        form.getExitBtn().addActionListener(this);
        form.getViewBtn().addActionListener(this);
        form.getSortBtn().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == form.getInsertBtn()) {
            onInsert();
        } else if (source == form.getUpdateBtn()) {
            onUpdate();
        } else if (source == form.getDelBtn()) {
            onDelete();
        } else if (source == form.getClearBtn()) {
            onClear();
        } else if (source == form.getExitBtn()) {
            onExit();
        } else if (source == form.getViewBtn()) {
            onView();
        } else if (source == form.getSortBtn()) {
            onSort();
        }
    }

    private void onInsert() {
        try {
            Students s = getStudentFromForm();
            int currentId = Integer.parseInt(s.getId());
            int nextId = dao.getNextId();

            if (currentId != nextId) {
                JOptionPane.showMessageDialog(form, "You have selected an existing student. Please use the Update button to modify this record or click Clear to insert a new one.", "Invalid Action", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Validation for required fields
            StringBuilder missing = new StringBuilder();
            if (s.getName().isEmpty()) missing.append("- Full Name\n");
            if (s.getDOB().isEmpty()) missing.append("- Date of Birth\n");
            if (s.getPhone().isEmpty()) missing.append("- Phone\n");
            if (s.getEmail().isEmpty()) missing.append("- Email\n");
            
            if (missing.length() > 0) {
                JOptionPane.showMessageDialog(form, "Please complete the following fields:\n" + missing.toString(), "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (dao.insert(s)) {
                JOptionPane.showMessageDialog(form, "Student inserted successfully!");
                dao.showTable(form.getTableModel());
                form.updateNextId();
                onClear();
            } else {
                JOptionPane.showMessageDialog(form, "Insert failed. Please try again.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Insert failed: " + ex.getMessage());
        }
    }

    private void onUpdate() {
        try {
            Students s = getStudentFromForm();
            int currentId = Integer.parseInt(s.getId());
            int nextId = dao.getNextId();

            if (currentId == nextId) {
                JOptionPane.showMessageDialog(form, "Please select a student from the table first to update their information.", "No Student Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (dao.update(s)) {
                JOptionPane.showMessageDialog(form, "Student updated successfully!");
                dao.showTable(form.getTableModel());
            } else {
                JOptionPane.showMessageDialog(form, "Update failed. No changes were made.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Update failed: " + ex.getMessage());
        }
    }

    private void onDelete() {
        try {
            Students s = getStudentFromForm();
            int currentId = Integer.parseInt(s.getId());
            int nextId = dao.getNextId();

            if (currentId == nextId) {
                JOptionPane.showMessageDialog(form, "Please select a student from the table first to delete.", "No Student Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(form, "Are you sure you want to delete this student?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.delete(s)) {
                    JOptionPane.showMessageDialog(form, "Student deleted successfully!");
                    dao.showTable(form.getTableModel());
                    form.updateNextId();
                    onClear();
                } else {
                    JOptionPane.showMessageDialog(form, "Delete failed. Student could not be removed.");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Delete failed: " + ex.getMessage());
        }
    }

    private void onView() {
        try {
            String id = form.getIdField().getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(form, "Please select a student first.");
                return;
            }
            Students s = dao.getById(id);
            if (s != null) {
                new StudentDetailView(form, s).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(form, "Student not found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "View failed: " + ex.getMessage());
        }
    }

    private void onSort() {
        try {
            if (!sortByName) {
                dao.sortTable(form.getTableModel(), "stu_name");
                sortByName = true;
                JOptionPane.showMessageDialog(form, "Sorted by Name.");
            } else {
                dao.sortTable(form.getTableModel(), "stu_id");
                sortByName = false;
                JOptionPane.showMessageDialog(form, "Sorted by ID.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Sort failed: " + ex.getMessage());
        }
    }

    private void onExit() {
        int confirm = JOptionPane.showConfirmDialog(form, "Are you sure you want to exit the application?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void onClear() {
        form.getIdField().setText("");
        form.getNameField().setText("");
        form.getDateField().setText("");
        form.getPhoneField().setText("");
        form.getEmailField().setText("");
        
        form.getGpGender().clearSelection();
        form.getGpMarital().clearSelection();
        form.getGpPayment().clearSelection();
        form.getGpShift().clearSelection();

        form.getPhotoPreview().setIcon(new ImageIcon(form.getClass().getResource("/icons/add_image.png")));
        form.setCurrentPhotoPath("");
        form.updateNextId();
        JOptionPane.showMessageDialog(form, "The input form has been cleared.");
    }

    private Students getStudentFromForm() {
        Students s = new Students();
        s.setId(form.getIdField().getText().trim());
        s.setName(form.getNameField().getText().trim());
        s.setGender(form.getMale().isSelected() ? "Male" : (form.getFemale().isSelected() ? "Female" : "Other"));
        s.setDOB(form.getDateField().getText().trim());
        s.setPhone(form.getPhoneField().getText().trim());
        s.setEmail(form.getEmailField().getText().trim());
        s.setProvince((String) form.getProvince().getSelectedItem());
        s.setMarital(form.getSingle().isSelected() ? "Single" : (form.getMarried().isSelected() ? "Married" : "Other"));
        s.setMajor((String) form.getMajor().getSelectedItem());
        s.setYearLevel((String) form.getYearL().getSelectedItem());
        s.setPayment(form.getPaid().isSelected() ? "Paid" : (form.getNoPaid().isSelected() ? "Not Paid" : "Scholarship"));
        s.setShift(form.getMorning().isSelected() ? "Morning" : (form.getAfternoon().isSelected() ? "Afternoon" : "Evening"));
        s.setPhotoPath(form.getCurrentPhotoPath());
        return s;
    }
}
