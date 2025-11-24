    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;
    import java.sql.*;

    public class RegistrationForm extends JFrame {
        JTextField usernameField, numberField;
        JPasswordField passwordField, confirmPasswordField;
        JRadioButton maleButton, femaleButton;
        ButtonGroup genderGroup;
        JButton registerButton;

        public RegistrationForm() {
            setTitle("User Registration");
            setSize(350, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(7, 2, 10, 10));

            // Form Fields
            add(new JLabel("Username:"));
            usernameField = new JTextField();
            add(usernameField);

            add(new JLabel("Number:"));
            numberField = new JTextField();
            add(numberField);

            add(new JLabel("Gender:"));
            JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            maleButton = new JRadioButton("Male");
            femaleButton = new JRadioButton("Female");
            genderGroup = new ButtonGroup();
            genderGroup.add(maleButton);
            genderGroup.add(femaleButton);
            genderPanel.add(maleButton);
            genderPanel.add(femaleButton);
            add(genderPanel);

            add(new JLabel("Password:"));
            passwordField = new JPasswordField();
            add(passwordField);

            add(new JLabel("Confirm Password:"));
            confirmPasswordField = new JPasswordField();
            add(confirmPasswordField);

            registerButton = new JButton("Register");
            add(registerButton);

            // Empty Label for spacing
            add(new JLabel());

            registerButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    registerUser();
                }
            });

            setVisible(true);
        }

        private void registerUser() {
            String username = usernameField.getText();
            String number = numberField.getText();
            String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "";
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (username.isEmpty() || number.isEmpty() || gender.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match");
                return;
            }

            // Oracle DB Connection
            try {
                Class.forName("oracle.jdbc.OracleDriver");

                Connection conn = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
conn.setAutoCommit(false);
                String query = "INSERT INTO system.users (username, phone_number, gender, password) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, number);
                ps.setString(3, gender);
                ps.setString(4, password); // In production, hash passwords!

                int result = ps.executeUpdate();
                conn.commit();
                if (result > 0) {
             
                    JOptionPane.showMessageDialog(this, "Registration Successful");
                } else {
                    JOptionPane.showMessageDialog(this, "Registration Failed");
                }

                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }

        public static void main(String[] args) {
            new RegistrationForm();
                  
        }
    }
