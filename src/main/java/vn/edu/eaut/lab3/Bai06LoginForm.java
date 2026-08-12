package vn.edu.eaut.lab3;

import javax.swing.*;
import java.awt.*;

public class Bai06LoginForm extends JFrame {
    private final JTextField txtUser = new JTextField(15);
    private final JPasswordField txtPass = new JPasswordField(15);
    private final JComboBox<String> cbRole = new JComboBox<>(new String[]{"Admin", "User"});
    private final JCheckBox chkShowPass = new JCheckBox("Hiển thị mật khẩu");

    public Bai06LoginForm() {
        setTitle("Bài 6 - Form Đăng Nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlForm = new JPanel(new GridLayout(4, 2, 8, 8));
        pnlForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlForm.add(new JLabel("Tài khoản:"));
        pnlForm.add(txtUser);
        pnlForm.add(new JLabel("Mật khẩu:"));
        pnlForm.add(txtPass);
        pnlForm.add(new JLabel("Vai trò:"));
        pnlForm.add(cbRole);
        pnlForm.add(new JLabel(""));
        pnlForm.add(chkShowPass);

        JButton btnLogin = new JButton("Đăng nhập");

        chkShowPass.addActionListener(e -> {
            if (chkShowPass.isSelected()) {
                txtPass.setEchoChar((char) 0);
            } else {
                txtPass.setEchoChar('•');
            }
        });

        btnLogin.addActionListener(e -> xuLyDangNhap());

        add(pnlForm, BorderLayout.CENTER);
        add(btnLogin, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void xuLyDangNhap() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        String role = (String) cbRole.getSelectedItem();

        if ((user.equals("admin") && pass.equals("123456") && "Admin".equals(role)) ||
            (user.equals("user") && pass.equals("123456") && "User".equals(role))) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Chào mừng " + user + " (" + role + ")");
        } else {
            JOptionPane.showMessageDialog(this, "Tài khoản, mật khẩu hoặc vai trò không đúng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai06LoginForm().setVisible(true));
    }
}