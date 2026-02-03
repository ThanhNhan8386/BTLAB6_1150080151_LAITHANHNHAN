package bai5;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class JobTitleTableModel extends AbstractTableModel {

    private final String[] columns = {"ID", "Job Title", "File", "Size", "Note"};
    private final List<JobTitle> data = new ArrayList<>();

    public void setData(List<JobTitle> jobTitles) {
        data.clear();
        if (jobTitles != null) {
            data.addAll(jobTitles);
        }
        fireTableDataChanged();
    }

    public JobTitle getAt(int row) {
        if (row < 0 || row >= data.size()) {
            return null;
        }
        return data.get(row);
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
        JobTitle jobTitle = data.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return jobTitle.getJobTitleId();
            case 1:
                return jobTitle.getJobTitle();
            case 2:
                return jobTitle.getJobSpecFileName();
            case 3:
                return jobTitle.getJobSpecSizeBytes() + " bytes";
            case 4:
                return jobTitle.getNote();
            default:
                return null;
        }
    }
}
