package ui;

import model.Employee;
import service.EmployeeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class EmployeeManagementUI extends JFrame {

    private static final Color BG_APP = new Color(0xF1, 0xF5, 0xF9);
    private static final Color ACCENT = new Color(0x0F, 0x76, 0x6E);
    private static final Color ACCENT_SOFT = new Color(0xCC, 0xFB, 0xF1);
    private static final Color TEXT_MUTED = new Color(0x64, 0x74, 0x8B);

    private final EmployeeService service = new EmployeeService();

    private JTextField txtId, txtName, txtSalary, txtSearch;
    private JComboBox<String> cbSearchType, cbSortType;
    private DefaultTableModel tableModel;
    private JTable table;

    private int selectedRow = -1;

    public EmployeeManagementUI() {
        setTitle("QLNV — Quản lý nhân viên");
        setMinimumSize(new Dimension(920, 620));
        setSize(980, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.setBackground(BG_APP);
        root.setBorder(new EmptyBorder(16, 20, 16, 20));

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildFormCard(), BorderLayout.CENTER);
        root.add(buildBottomSection(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);

        JLabel title = new JLabel("Quản lý nhân viên");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        title.setForeground(new Color(0x0F, 0x17, 0x2A));

        JLabel sub = new JLabel("Danh sách, tìm kiếm, sắp xếp — cấu trúc dữ liệu & thuật toán");
        sub.setFont(sub.getFont().deriveFont(Font.PLAIN, 12f));
        sub.setForeground(TEXT_MUTED);

        JPanel textCol = new JPanel();
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.setOpaque(false);
        textCol.add(title);
        textCol.add(Box.createVerticalStrut(4));
        textCol.add(sub);

        p.add(textCol, BorderLayout.WEST);
        return p;
    }

    private JPanel buildFormCard() {
        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);

        JPanel formCard = cardPanel("Thông tin nhân viên");
        formCard.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.WEST;

        Font labelFont = getFont().deriveFont(Font.PLAIN, 12f);

        JLabel lId = new JLabel("Mã NV");
        lId.setFont(labelFont);
        JLabel lName = new JLabel("Họ tên");
        lName.setFont(labelFont);
        JLabel lSal = new JLabel("Lương (VND)");
        lSal.setFont(labelFont);

        txtId = field(14);
        txtName = field(22);
        txtSalary = field(14);

        g.gridx = 0;
        g.gridy = 0;
        g.weightx = 0;
        formCard.add(lId, g);
        g.gridx = 1;
        g.weightx = 0.25;
        formCard.add(txtId, g);
        g.gridx = 2;
        g.weightx = 0;
        formCard.add(lName, g);
        g.gridx = 3;
        g.weightx = 0.35;
        formCard.add(txtName, g);
        g.gridx = 4;
        g.weightx = 0;
        formCard.add(lSal, g);
        g.gridx = 5;
        g.weightx = 0.2;
        formCard.add(txtSalary, g);

        JButton btnAdd = accentButton("Thêm nhân viên");
        g.gridx = 6;
        g.weightx = 0;
        g.fill = GridBagConstraints.HORIZONTAL;
        formCard.add(btnAdd, g);

        tableModel = new DefaultTableModel(new String[]{"Mã NV", "Họ tên", "Lương"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(ACCENT_SOFT);
        table.setSelectionForeground(new Color(0x13, 0x4E, 0x4A));

        DefaultTableCellRenderer rightAlign = new DefaultTableCellRenderer();
        rightAlign.setHorizontalAlignment(SwingConstants.RIGHT);
        table.getColumnModel().getColumn(2).setCellRenderer(rightAlign);

        JTableHeader header = table.getTableHeader();
        header.setFont(header.getFont().deriveFont(Font.BOLD, 12f));
        header.setBackground(new Color(0xF8, 0xFA, 0xFC));
        header.setForeground(new Color(0x33, 0x41, 0x55));
        header.setReorderingAllowed(false);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    String salaryText = tableModel.getValueAt(selectedRow, 2).toString();
                    salaryText = salaryText.replace(" VND", "").replace(".", "").trim();
                    txtSalary.setText(salaryText);
                    txtId.setEditable(false);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE2, 0xE8, 0xF0), 1),
                new EmptyBorder(0, 0, 0, 0)));
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel tableWrap = cardPanel("Danh sách");
        tableWrap.setLayout(new BorderLayout());
        tableWrap.add(scroll, BorderLayout.CENTER);

        center.add(formCard, BorderLayout.NORTH);
        center.add(tableWrap, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> addEmployee());
        return center;
    }

    private JPanel buildBottomSection() {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setOpaque(false);

        JPanel searchCard = cardPanel("Tìm kiếm");
        searchCard.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));
        cbSearchType = new JComboBox<>(new String[]{"Theo mã ID", "Theo tên", "Theo mức lương"});
        txtSearch = field(18);
        JButton btnSearch = accentButton("Tìm");
        searchCard.add(cbSearchType);
        searchCard.add(txtSearch);
        searchCard.add(btnSearch);

        JPanel actionCard = cardPanel("Sắp xếp & thao tác");
        actionCard.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));
        cbSortType = new JComboBox<>(new String[]{"Theo mã ID", "Theo tên", "Theo mức lương"});
        actionCard.add(new JLabel("Tiêu chí:"));
        actionCard.add(cbSortType);
        actionCard.add(ghostButton("Tăng dần", e -> sortEmployees(true)));
        actionCard.add(ghostButton("Giảm dần", e -> sortEmployees(false)));
        actionCard.add(Box.createHorizontalStrut(8));
        actionCard.add(ghostButton("Cập nhật", e -> updateEmployee()));
        actionCard.add(ghostButton("Xóa", e -> deleteEmployee()));
        actionCard.add(ghostButton("Hoàn tác", e -> undo()));
        actionCard.add(ghostButton("Làm lại", e -> redo()));
        JButton btnRefresh = accentButton("Làm mới");
        btnRefresh.addActionListener(e -> refreshTable());
        actionCard.add(btnRefresh);

        col.add(searchCard);
        col.add(Box.createVerticalStrut(8));
        col.add(actionCard);

        btnSearch.addActionListener(e -> searchEmployee());
        return col;
    }

    private JPanel cardPanel(String title) {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE2, 0xE8, 0xF0), 1),
                BorderFactory.createCompoundBorder(
                        new EmptyBorder(12, 14, 12, 14),
                        BorderFactory.createTitledBorder(
                                BorderFactory.createEmptyBorder(),
                                title,
                                javax.swing.border.TitledBorder.LEFT,
                                javax.swing.border.TitledBorder.TOP,
                                getFont().deriveFont(Font.BOLD, 12f),
                                ACCENT))));
        return p;
    }

    private JTextField field(int columns) {
        JTextField t = new JTextField(columns);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCB, 0xD5, 0xE1), 1),
                new EmptyBorder(6, 8, 6, 8)));
        return t;
    }

    private JButton accentButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(ACCENT);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(8, 14, 8, 14));
        b.setFont(b.getFont().deriveFont(Font.BOLD, 12f));
        return b;
    }

    private JButton ghostButton(String text, java.awt.event.ActionListener listener) {
        JButton b = new JButton(text);
        b.setForeground(ACCENT);
        b.setContentAreaFilled(false);
        b.setBorderPainted(true);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0x99, 0xF6, 0xE4), 1),
                new EmptyBorder(6, 12, 6, 12)));
        b.setFont(b.getFont().deriveFont(Font.PLAIN, 12f));
        b.addActionListener(listener);
        return b;
    }

    private String mapSearchType(String display) {
        return switch (display) {
            case "Theo mã ID" -> "By ID";
            case "Theo tên" -> "By Name";
            case "Theo mức lương" -> "By Salary";
            default -> display;
        };
    }

    private String mapSortType(String display) {
        return mapSearchType(display);
    }

    private void addEmployee() {
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            service.addEmployee(id, name, salary);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Đã thêm nhân viên thành công.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteEmployee() {
        try {
            String id = txtId.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên trong bảng.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            service.deleteEmployee(id);
            refreshTable();
            clearFields();
            selectedRow = -1;
            JOptionPane.showMessageDialog(this, "Đã xóa nhân viên.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateEmployee() {
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            service.updateEmployee(id, name, salary);
            refreshTable();
            clearFields();
            selectedRow = -1;
            JOptionPane.showMessageDialog(this, "Đã cập nhật thông tin.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void undo() {
        try {
            service.undo();
            refreshTable();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void redo() {
        try {
            service.redo();
            refreshTable();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void searchEmployee() {
        String keyword = txtSearch.getText().trim();
        String type = mapSearchType(cbSearchType.getSelectedItem().toString());
        List<Employee> results = service.search(keyword, type);
        loadTable(results);
    }

    private void sortEmployees(boolean ascending) {
        String type = mapSortType(cbSortType.getSelectedItem().toString());
        service.sort(type, ascending);
        refreshTable();
    }

    private void refreshTable() {
        loadTable(service.getAllEmployees());
    }

    private void loadTable(List<Employee> list) {
        tableModel.setRowCount(0);
        NumberFormat formatter = NumberFormat.getInstance(Locale.forLanguageTag("vi-VN"));
        for (Employee e : list) {
            tableModel.addRow(new Object[]{
                    e.getId(),
                    e.getName(),
                    formatter.format(e.getSalary()) + " VND"
            });
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtSalary.setText("");
        txtId.setEditable(true);
    }
}
