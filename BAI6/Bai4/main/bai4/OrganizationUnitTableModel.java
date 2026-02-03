package bai4;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class OrganizationUnitTableModel extends AbstractTableModel {

    private final String[] columns = {"ID", "Unit Code", "Name", "Description"};
    private final List<OrganizationUnit> data = new ArrayList<>();

    public void setUnits(List<OrganizationUnit> units) {
        data.clear();
        if (units != null) {
            data.addAll(units);
        }
        fireTableDataChanged();
    }

    public OrganizationUnit getAt(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= data.size()) {
            return null;
        }
        return data.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return data.size();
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
        OrganizationUnit unit = data.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return unit.getOrgUnitId();
            case 1:
                return unit.getUnitCode();
            case 2:
                return unit.getName();
            case 3:
                return unit.getDescription();
            default:
                return null;
        }
    }
}
