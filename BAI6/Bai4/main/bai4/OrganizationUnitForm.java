package bai4;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class OrganizationUnitForm extends JFrame {

    private final JTextField txtUnitId = new JTextField();
    private final JTextField txtName = new JTextField();
    private final JTextArea txtDescription = new JTextArea(4, 20);
    private final JButton btnSave = createPrimaryButton("Save");
    private final JButton btnCancel = createGhostButton("Cancel");
    private final JButton btnDelete = new JButton("Delete Selected");

    private final JTable tblUnits = new JTable();
    private final OrganizationUnitTableModel tableModel = new OrganizationUnitTableModel();
    private final OrganizationUnitDao dao = new OrganizationUnitDao();

    private Integer editingId = null;

    public OrganizationUnitForm() {
        setTitle("BÀI 4 - Add Organization Unit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(820, 620));
        initLookAndFeel();
        initUI();
        pack();
        setLocationRelativeTo(null);
        loadUnits();
    }

    private void initLookAndFeel() {
        UIManager.put("Table.showGrid", Boolean.FALSE);
        UIManager.put("Table.alternateRowColor", new Color(248, 248, 252));
    }

    private void initUI() {
        JPanel wrapper = new JPanel();
        wrapper.setBackground(new Color(245, 248, 255));
        wrapper.setBorder(new EmptyBorder(24, 32, 24, 32));

        JLabel lblHeader = new JLabel("Add Organization Unit");
        lblHeader.setFont(lblHeader.getFont().deriveFont(Font.BOLD, 22f));
        lblHeader.setForeground(new Color(37, 56, 88));

        JLabel lblUnitId = new JLabel("Unit Id");
        styleFieldLabel(lblUnitId);
        styleRoundedField(txtUnitId);

        JLabel lblName = new JLabel("Name*");
        styleFieldLabel(lblName);
        styleRoundedField(txtName);

        JLabel lblDescription = new JLabel("Description");
        styleFieldLabel(lblDescription);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        txtDescription.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 240)),
                new EmptyBorder(8, 12, 8, 12)
        ));
        JScrollPane descriptionScroll = new JScrollPane(txtDescription);

        JLabel lblNote = new JLabel("This unit will be added under Organization");
        lblNote.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        lblNote.setForeground(new Color(120, 132, 158));

        JLabel lblRequired = new JLabel("* Required");
        lblRequired.setHorizontalAlignment(SwingConstants.RIGHT);
        lblRequired.setForeground(new Color(112, 128, 144));

        btnSave.addActionListener(this::handleSave);
        btnCancel.addActionListener(e -> resetForm());

        btnDelete.setForeground(new Color(201, 34, 49));
        btnDelete.addActionListener(this::handleDelete);

        tblUnits.setModel(tableModel);
        tblUnits.setRowHeight(26);
        tblUnits.setSelectionBackground(new Color(232, 247, 255));
        tblUnits.setSelectionForeground(new Color(33, 42, 62));
        tblUnits.getSelectionModel().addListSelectionListener(new RowSelectionListener());
        JScrollPane tableScroll = new JScrollPane(tblUnits);
        tableScroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        GroupLayout layout = new GroupLayout(formPanel);
        formPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addComponent(lblHeader)
                        .addComponent(lblUnitId)
                        .addComponent(txtUnitId)
                        .addComponent(lblName)
                        .addComponent(txtName)
                        .addComponent(lblDescription)
                        .addComponent(descriptionScroll)
                        .addComponent(lblNote)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(lblRequired)
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSave, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
                        .addComponent(btnDelete, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
                        .addComponent(tableScroll)
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(lblHeader)
                        .addGap(10)
                        .addComponent(lblUnitId)
                        .addComponent(txtUnitId, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(12)
                        .addComponent(lblName)
                        .addComponent(txtName, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(12)
                        .addComponent(lblDescription)
                        .addComponent(descriptionScroll, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblNote)
                        .addGap(12)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblRequired)
                                .addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSave, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE))
                        .addGap(18)
                        .addComponent(btnDelete, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(tableScroll, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
        );

        wrapper.add(formPanel);
        setContentPane(wrapper);
    }

    private void handleSave(ActionEvent e) {
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        OrganizationUnit unit = new OrganizationUnit();
        unit.setOrgUnitId(editingId == null ? 0 : editingId);
        unit.setUnitCode(txtUnitId.getText().trim());
        unit.setName(name);
        unit.setDescription(txtDescription.getText().trim());
        try {
            if (editingId == null) {
                dao.insert(unit);
                JOptionPane.showMessageDialog(this, "Saved successfully");
            } else {
                dao.update(unit);
                JOptionPane.showMessageDialog(this, "Updated successfully");
            }
            resetForm();
            loadUnits();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete(ActionEvent e) {
        OrganizationUnit unit = getSelectedUnit();
        if (unit == null) {
            JOptionPane.showMessageDialog(this, "Select a record in the table first");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete Organization Unit '" + unit.getName() + "'?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.delete(unit.getOrgUnitId());
                resetForm();
                loadUnits();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadUnits() {
        try {
            tableModel.setUnits(dao.findAll());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cannot load data", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtUnitId.setText("");
        txtName.setText("");
        txtDescription.setText("");
        editingId = null;
        tblUnits.clearSelection();
        btnSave.setText("Save");
    }

    private OrganizationUnit getSelectedUnit() {
        int row = tblUnits.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return tableModel.getAt(row);
    }

    private void populateForm(OrganizationUnit unit) {
        if (unit == null) {
            return;
        }
        editingId = unit.getOrgUnitId();
        txtUnitId.setText(unit.getUnitCode());
        txtName.setText(unit.getName());
        txtDescription.setText(unit.getDescription());
        btnSave.setText("Update");
    }

    private void styleFieldLabel(JLabel label) {
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        label.setForeground(new Color(90, 108, 142));
    }

    private void styleRoundedField(JTextField textField) {
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 240)),
                new EmptyBorder(8, 12, 8, 12)
        ));
        textField.setBackground(Color.WHITE);
    }

    private JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(116, 199, 65));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton createGhostButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(245, 248, 255));
        button.setForeground(new Color(88, 112, 140));
        button.setBorder(BorderFactory.createLineBorder(new Color(200, 209, 223)));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private class RowSelectionListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                populateForm(getSelectedUnit());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrganizationUnitForm().setVisible(true));
    }
}
