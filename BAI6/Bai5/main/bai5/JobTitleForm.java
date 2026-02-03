package bai5;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.SQLException;

public class JobTitleForm extends JFrame {

    private final JTextField txtJobTitle = new JTextField();
    private final JTextArea txtDescription = new JTextArea(3, 20);
    private final JTextArea txtNote = new JTextArea(3, 20);
    private final JCheckBox chkNote = new JCheckBox("Note");
    private final JTextField txtFileName = new JTextField();
    private final JLabel lblFileInfo = new JLabel("No file chosen");
    private final JButton btnBrowse = new JButton("Browse");
    private final JButton btnSave = createPrimaryButton("Save");
    private final JButton btnCancel = createGhostButton("Cancel");

    private byte[] currentFileContent;

    private final JobTitleDao dao = new JobTitleDao();
    private final JobTitleTableModel tableModel = new JobTitleTableModel();
    private final JTable tblJobTitles = new JTable(tableModel);

    public JobTitleForm() {
        setTitle("BÀI 5 - Add Job Title");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(860, 600));
        initUI();
        loadData();
        pack();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        UIManager.put("Table.showGrid", Boolean.FALSE);

        JPanel container = new JPanel();
        container.setBackground(new Color(245, 247, 255));
        container.setBorder(new EmptyBorder(30, 36, 30, 36));

        JLabel lblHeader = new JLabel("Add Job Title");
        lblHeader.setFont(lblHeader.getFont().deriveFont(Font.BOLD, 22f));
        lblHeader.setForeground(new Color(39, 57, 92));

        styleRoundedField(txtJobTitle);
        styleRoundedField(txtFileName);
        txtFileName.setEditable(false);

        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        txtDescription.setBorder(createTextareaBorder());

        txtNote.setLineWrap(true);
        txtNote.setWrapStyleWord(true);
        txtNote.setBorder(createTextareaBorder());
        txtNote.setEnabled(false);

        chkNote.setOpaque(false);
        chkNote.setForeground(new Color(86, 104, 138));
        chkNote.addActionListener(e -> txtNote.setEnabled(chkNote.isSelected()));

        lblFileInfo.setForeground(new Color(130, 140, 160));

        btnBrowse.addActionListener(this::handleBrowse);
        btnSave.addActionListener(this::handleSave);
        btnCancel.addActionListener(e -> resetForm());

        JLabel lblJobTitle = new JLabel("Job Title*");
        JLabel lblDescription = new JLabel("Job Description");
        JLabel lblJobSpec = new JLabel("Job Specification");
        JLabel lblAccept = new JLabel("Accepts up to 1MB");
        lblAccept.setForeground(new Color(130, 140, 160));

        JLabel lblRequired = new JLabel("* Required");
        lblRequired.setForeground(new Color(120, 132, 158));

        JScrollPane descriptionScroll = new JScrollPane(txtDescription);
        descriptionScroll.setBorder(BorderFactory.createEmptyBorder());
        JScrollPane noteScroll = new JScrollPane(txtNote);
        noteScroll.setBorder(BorderFactory.createEmptyBorder());
        JScrollPane tableScroll = new JScrollPane(tblJobTitles);
        tableScroll.setBorder(BorderFactory.createEmptyBorder());
        tblJobTitles.setRowHeight(26);
        tblJobTitles.setSelectionBackground(new Color(232, 242, 255));

        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        GroupLayout layout = new GroupLayout(formPanel);
        formPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addComponent(lblHeader)
                        .addComponent(lblJobTitle)
                        .addComponent(txtJobTitle)
                        .addComponent(lblDescription)
                        .addComponent(descriptionScroll)
                        .addComponent(lblJobSpec)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(btnBrowse, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtFileName)
                                .addComponent(lblFileInfo))
                        .addComponent(lblAccept)
                        .addComponent(chkNote)
                        .addComponent(noteScroll)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(lblRequired)
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSave, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
                        .addComponent(tableScroll)
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(lblHeader)
                        .addGap(10)
                        .addComponent(lblJobTitle)
                        .addComponent(txtJobTitle, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(12)
                        .addComponent(lblDescription)
                        .addComponent(descriptionScroll, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                        .addGap(12)
                        .addComponent(lblJobSpec)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(btnBrowse, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtFileName, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblFileInfo))
                        .addComponent(lblAccept)
                        .addGap(8)
                        .addComponent(chkNote)
                        .addComponent(noteScroll, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblRequired)
                                .addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSave, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE))
                        .addGap(15)
                        .addComponent(tableScroll, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
        );

        container.add(formPanel);
        setContentPane(container);
    }

    private void handleBrowse(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (file.length() > 1_048_576) {
                JOptionPane.showMessageDialog(this, "File must be <= 1MB", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                currentFileContent = Files.readAllBytes(file.toPath());
                txtFileName.setText(file.getName());
                lblFileInfo.setText(String.format("%d bytes", file.length()));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "File error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleSave(ActionEvent e) {
        String jobTitle = txtJobTitle.getText().trim();
        if (jobTitle.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Job Title is required", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (currentFileContent != null && currentFileContent.length > 1_048_576) {
            JOptionPane.showMessageDialog(this, "File must be <= 1MB", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JobTitle entity = new JobTitle();
        entity.setJobTitle(jobTitle);
        entity.setDescription(txtDescription.getText().trim());
        entity.setJobSpecFileName(txtFileName.getText());
        entity.setJobSpecContent(currentFileContent == null ? new byte[0] : currentFileContent);
        entity.setNote(chkNote.isSelected() ? txtNote.getText().trim() : null);

        try {
            dao.insert(entity);
            JOptionPane.showMessageDialog(this, "Saved successfully");
            resetForm();
            loadData();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData() {
        try {
            tableModel.setData(dao.findAll());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cannot load data", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtJobTitle.setText("");
        txtDescription.setText("");
        txtFileName.setText("");
        lblFileInfo.setText("No file chosen");
        chkNote.setSelected(false);
        txtNote.setText("");
        txtNote.setEnabled(false);
        currentFileContent = null;
    }

    private void styleRoundedField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 240)),
                new EmptyBorder(8, 12, 8, 12)
        ));
        field.setBackground(Color.WHITE);
    }

    private javax.swing.border.Border createTextareaBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 240)),
                new EmptyBorder(8, 12, 8, 12)
        );
    }

    private JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(116, 199, 65));
        button.setForeground(Color.WHITE);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }

    private JButton createGhostButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(245, 248, 255));
        button.setForeground(new Color(88, 112, 140));
        button.setBorder(BorderFactory.createLineBorder(new Color(200, 209, 223)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JobTitleForm().setVisible(true));
    }
}
