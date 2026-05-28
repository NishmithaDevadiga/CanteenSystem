import javax.swing.*; // For GUI components
import java.awt.*; // For layout and colors
import java.awt.event.*; // For event handling
import java.sql.*; // For database connectivity

// LoginPage class extending JFrame and implementing ActionListener
public class LoginPage extends JFrame implements ActionListener {

    JTextField userField; // Text field for username
    JPasswordField passField; // Password field
    JButton loginBtn; // Login button
    JCheckBox showPass; // Checkbox to show/hide password

    // Constructor to design login UI
    public LoginPage() {
        setTitle("Canteen Login");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null); // Absolute layout
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("LOGIN"); // Title label
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(150, 20, 100, 30);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:"); // Username label
        userLabel.setBounds(50, 80, 100, 25);
        panel.add(userLabel);

        userField = new JTextField(); // Input field
        userField.setBounds(150, 80, 150, 25);
        panel.add(userField);

        JLabel passLabel = new JLabel("Password:"); // Password label
        passLabel.setBounds(50, 120, 100, 25);
        panel.add(passLabel);

        passField = new JPasswordField(); // Password input
        passField.setBounds(150, 120, 150, 25);
        panel.add(passField);

        showPass = new JCheckBox("Show Password"); // Checkbox
        showPass.setBounds(150, 150, 150, 20);
        panel.add(showPass);

        // Toggle password visibility
        showPass.addActionListener(e -> {
            if(showPass.isSelected()) {
                passField.setEchoChar((char)0);
            } else {
                passField.setEchoChar((char)8226); // ●
            }
        });

        loginBtn = new JButton("Login"); // Login button
        loginBtn.setBounds(130, 190, 100, 30);
        loginBtn.setBackground(new Color(0, 153, 76));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        panel.add(loginBtn);

        loginBtn.addActionListener(this); // Button click event

        add(panel);
        setVisible(true);
    }

    // Action performed when login button is clicked
    public void actionPerformed(ActionEvent e) {

        String user = userField.getText().trim(); // Get username
        String pass = new String(passField.getPassword()).trim(); // Get password

        // Validation: check empty fields
        if(user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password!");
            return;
        }

        try {
            // Database connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/canteen","root",""
            );

            // SQL query to validate user
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, user);
            pst.setString(2, pass);

            ResultSet rs = pst.executeQuery();

            // Check login success
            if(rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Success!");
                new OrderPage(user); // Open order page
                dispose(); // Close login page
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }

            con.close(); // Close connection

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex);
        }
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPage());
    }
}