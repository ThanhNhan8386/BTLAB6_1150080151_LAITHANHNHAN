package bai6;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class AppUserTableModel extends AbstractTableModel {

    private final String[] columns = {"ID", "Username", "Fullname", "Email"};
    private final List<AppUser> users = new ArrayList<>();

    public void setUsers(List<AppUser> data) {
        users.clear();
        if (data != null) {
            users.addAll(data);
        }
        fireTableDataChanged();
    }

    public AppUser getAt(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= users.size()) {
            return null;
        }
        return users.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return users.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        AppUser user = users.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return user.getUserId();
            case 1:
                return user.getUsername();
            case 2:
                return user.getFullname();
            case 3:
                return user.getEmail();
            default:
                return null;
        }
    }
}
