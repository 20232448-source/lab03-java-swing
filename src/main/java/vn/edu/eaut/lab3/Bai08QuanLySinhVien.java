package vn.edu.eaut.lab3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Bai08QuanLySinhVien extends JFrame {
    private final JTextField txtId = new JTextField(10);
    private final JTextField txtName = new JTextField(15);
    private final JTextField txtGpa = new JTextField(5);

    private final DefaultTableModel tableModel = new DefaultTableModel(
        new String[]{"Mã SV", "Họ tên", "ĐTB", "Xếp loại"}, 0
    );
    private final JTable table = new JTable(tableModel);
    private final List<Student> list = new ArrayList<>();

    public Bai08QuanLySinhVien() {
        setTitle("Bài 8 - Quản lý sinh viên (JTable)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlForm = new JPanel(new GridLayout(3, 2, 5, 5));
        pnlForm.add(new JLabel("Mã SV:"));
        pnlForm.add(txtId);
        pnlForm.add(new JLabel("Họ tên:"));
        pnlForm.add(txtName);
        pnlForm.add(new JLabel("Điểm TB:"));
        pnlForm.add(txtGpa);

        JPanel pnlBtns = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Thêm");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnClear = new JButton("Làm mới");

        pnlBtns.add(btnAdd);
        pnlBtns.add(btnEdit);
        pnlBtns.add(btnDelete);
        pnlBtns.add(btnClear);

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlBtns, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> themSV());
        btnEdit.addActionListener(e -> suaSV());
        btnDelete.addActionListener(e -> xoaSV());
        btnClear.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtGpa.setText(tableModel.getValueAt(row, 2).toString());
            }
        });

        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setSize(550, 400);
        setLocationRelativeTo(null);
    }

    private void hienThiTable() {
        tableModel.setRowCount(0);
        for (Student s : list) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getGpa(), s.getRank()});
        }
    }

    private void themSV() {
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            double gpa = Double.parseDouble(txtGpa.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không được để trống thông tin!");
                return;
            }
            if (gpa < 0 || gpa > 10) {
                JOptionPane.showMessageDialog(this, "ĐTB phải từ 0 đến 10!");
                return;
            }

            list.add(new Student(id, name, gpa));
            hienThiTable();
            lamMoi();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ĐTB phải là số hợp lệ!");
        }
    }

    private void suaSV() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần sửa!");
            return;
        }
        try {
            double gpa = Double.parseDouble(txtGpa.getText().trim());
            Student s = list.get(row);
            s.setId(txtId.getText().trim());
            s.setName(txtName.getText().trim());
            s.setGpa(gpa);
            hienThiTable();
            lamMoi();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ĐTB phải là số hợp lệ!");
        }
    }

    private void xoaSV() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
            return;
        }
        list.remove(row);
        hienThiTable();
        lamMoi();
    }

    private void lamMoi() {
        txtId.setText("");
        txtName.setText("");
        txtGpa.setText("");
        table.clearSelection();
        txtId.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai08QuanLySinhVien().setVisible(true));
    }
}