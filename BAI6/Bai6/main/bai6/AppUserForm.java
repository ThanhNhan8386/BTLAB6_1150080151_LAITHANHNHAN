package bai6;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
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
import java.util.regex.Pattern;

public class AppUserForm extends JFrame {

    private final JTextField txtUsername = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final JTextField txtFullname = new JTextField();
    private final JTextField txtEmail = new JTextField();

    private final JButton btnCreate = createActionButton("Create", new Color(46, 204, 113));
    private final JButton btnUpdate = createActionButton("Update", new Color(52, 152, 219));
    private final JButton btnDelete = createActionButton("Delete", new Color(231, 76, 60));
    private final JButton btnReset = createActionButton("Reset", new Color(241, 196, 15));

    private final AppUserDao dao = new AppUserDao();
    private final AppUserTableModel tableModel = new AppUserTableModel();
    private final JTable tblUsers = new JTable(tableModel);

    private Integer editingId = null;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@]+@[^@]+\\.[^@]+$");

    public AppUserForm() {
        setTitle("BÀI 6 - User Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(960, 560));
        initLookAndFeel();
        initUI();
        loadUsers();
        pack();
        setLocationRelativeTo(null);
    }

    private void initLookAndFeel() {
        UIManager.put("Table.showGrid", Boolean.FALSE);
        UIManager.put("Table.alternateRowColor", new Color(19, 32, 47));
    }

    private void initUI() {
        JPanel root = new JPanel();
        root.setBackground(new Color(5, 15, 32));
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("USER EDITION");
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));

        JPanel editionPanel = createEditionPanel();
        JPanel listPanel = createListPanel();

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(tabbedPane.getFont().deriveFont(Font.BOLD, 13f));
        tabbedPane.addTab("USER EDITION", editionPanel);
        tabbedPane.addTab("USER LIST", listPanel);

        GroupLayout layout = new GroupLayout(root);
        root.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addComponent(title)
                        .addComponent(tabbedPane)
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(title)
                        .addComponent(tabbedPane)
        );

        setContentPane(root);
    }

    private JPanel createEditionPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(9, 18, 41));
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel lblUsername = createFieldLabel("Username");
        JLabel lblPassword = createFieldLabel("Password");
        JLabel lblFullname = createFieldLabel("Fullname");
        JLabel lblEmail = createFieldLabel("Email");

        styleField(txtUsername);
        styleField(txtPassword);
        styleField(txtFullname);
        styleField(txtEmail);

        btnCreate.addActionListener(this::handleCreate);
        btnUpdate.addActionListener(this::handleUpdate);
        btnDelete.addActionListener(this::handleDelete);
        btnReset.addActionListener(e -> resetForm());

        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup()
                                .addComponent(lblUsername)
                                .addComponent(txtUsername)
                                .addComponent(lblFullname)
                                .addComponent(txtFullname)
                                .addComponent(btnCreate, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup()
                                .addComponent(lblPassword)
                                .addComponent(txtPassword)
                                .addComponent(lblEmail)
                                .addComponent(txtEmail)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnUpdate, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnDelete, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnReset, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)))
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblUsername)
                                .addComponent(lblPassword))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(txtUsername, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPassword, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE))
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblFullname)
                                .addComponent(lblEmail))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(txtFullname, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtEmail, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE))
                        .addGap(28)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(btnCreate, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnUpdate, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDelete, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnReset, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE))
        );

        return panel;
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(9, 18, 41));
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        tblUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblUsers.setRowHeight(26);
        tblUsers.setForeground(Color.WHITE);
        tblUsers.setBackground(new Color(14, 26, 50));
        tblUsers.setSelectionBackground(new Color(33, 150, 243));
        tblUsers.setSelectionForeground(Color.WHITE);
        tblUsers.getSelectionModel().addListSelectionListener(new TableSelectionHandler());

        JScrollPane scrollPane = new JScrollPane(tblUsers);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        panel.setLayout(new GroupLayout(panel));
        GroupLayout layout = (GroupLayout) panel.getLayout();
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(scrollPane));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(scrollPane));
        return panel;
    }

    private void handleCreate(ActionEvent e) {
        AppUser user = buildUserFromForm();
        if (user == null) {
            return;
        }
        try {
            dao.insert(user);
            JOptionPane.showMessageDialog(this, "User created");
            resetForm();
            loadUsers();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdate(ActionEvent e) {
        if (editingId == null) {
            JOptionPane.showMessageDialog(this, "Select a user from the list first");
            return;
        }
        AppUser user = buildUserFromForm();
        if (user == null) {
            return;
        }
        user.setUserId(editingId);
        try {
            dao.update(user);
            JOptionPane.showMessageDialog(this, "User updated");
            resetForm();
            loadUsers();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete(ActionEvent e) {
        AppUser selected = getSelectedUser();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a user from the list tab");
            return;
        }
        int option = JOptionPane.showConfirmDialog(this,
                "Delete user '" + selected.getUsername() + "'?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            try {
                dao.delete(selected.getUserId());
                resetForm();
                loadUsers();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private AppUser buildUserFromForm() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String fullname = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();

        if (username.length() < 3 || username.length() > 50) {
            JOptionPane.showMessageDialog(this, "Username must be 3-50 characters", "Validation", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password is required", "Validation", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (fullname.length() > 100) {
            JOptionPane.showMessageDialog(this, "Fullname must be <=100 characters", "Validation", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (!email.isEmpty() && !EMAIL_PATTERN.matcher(email).matches()) {
            JOptionPane.showMessageDialog(this, "Email format is invalid", "Validation", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(password);
        user.setFullname(fullname.isEmpty() ? null : fullname);
        user.setEmail(email.isEmpty() ? null : email);
        return user;
    }

    private void loadUsers() {
        try {
            tableModel.setUsers(dao.findAll());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cannot load data", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullname.setText("");
        txtEmail.setText("");
        editingId = null;
        tblUsers.clearSelection();
    }

    private AppUser getSelectedUser() {
        int row = tblUsers.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return tableModel.getAt(row);
    }

    private void populateForm(AppUser user) {
        if (user == null) {
            return;
        }
        editingId = user.getUserId();
        txtUsername.setText(user.getUsername());
        txtPassword.setText(user.getPassword());
        txtFullname.setText(user.getFullname());
        txtEmail.setText(user.getEmail());
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(173, 189, 220));
        label.setFont(label.getFont().deriveFont(Font.BOLD, 13f));
        return label;
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(14, 26, 50));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(33, 54, 90)),
                new EmptyBorder(8, 12, 8, 12)
        ));
    }

    private JButton createActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }

    private class TableSelectionHandler implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                populateForm(getSelectedUser());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppUserForm().setVisible(true));
    }
}
