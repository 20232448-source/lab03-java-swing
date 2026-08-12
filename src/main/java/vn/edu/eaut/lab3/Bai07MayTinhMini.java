package vn.edu.eaut.lab3;

import javax.swing.*;
import java.awt.*;

public class Bai07MayTinhMini extends JFrame {
    private final JTextField txtA = new JTextField(10);
    private final JTextField txtB = new JTextField(10);
    private final JTextField txtResult = new JTextField(15);
    private final JTextArea txtHistory = new JTextArea(8, 30);

    public Bai07MayTinhMini() {
        setTitle("Bài 7 - Máy tính Mini");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlInput = new JPanel(new GridLayout(3, 2, 5, 5));
        pnlInput.add(new JLabel("Số thứ nhất:"));
        pnlInput.add(txtA);
        pnlInput.add(new JLabel("Số thứ hai:"));
        pnlInput.add(txtB);
        pnlInput.add(new JLabel("Kết quả:"));
        txtResult.setEditable(false);
        pnlInput.add(txtResult);

        JPanel pnlBtns = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("+");
        JButton btnSub = new JButton("-");
        JButton btnMul = new JButton("*");
        JButton btnDiv = new JButton("/");
        JButton btnClear = new JButton("Clear");

        pnlBtns.add(btnAdd);
        pnlBtns.add(btnSub);
        pnlBtns.add(btnMul);
        pnlBtns.add(btnDiv);
        pnlBtns.add(btnClear);

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlInput, BorderLayout.CENTER);
        pnlTop.add(pnlBtns, BorderLayout.SOUTH);

        txtHistory.setEditable(false);

        btnAdd.addActionListener(e -> tinh('+'));
        btnSub.addActionListener(e -> tinh('-'));
        btnMul.addActionListener(e -> tinh('*'));
        btnDiv.addActionListener(e -> tinh('/'));
        btnClear.addActionListener(e -> {
            txtA.setText(""); txtB.setText(""); txtResult.setText("");
            txtA.requestFocus();
        });

        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(txtHistory), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void tinh(char op) {
        try {
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            double res = 0;

            if (op == '/' && Math.abs(b) < 1e-9) {
                JOptionPane.showMessageDialog(this, "Lỗi: Không thể chia cho 0!", "Lỗi toán học", JOptionPane.ERROR_MESSAGE);
                return;
            }

            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/': res = a / b; break;
            }

            txtResult.setText(String.valueOf(res));
            txtHistory.append(String.format("%.2f %c %.2f = %.2f\n", a, op, b, res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập định dạng số hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai07MayTinhMini().setVisible(true));
    }
}