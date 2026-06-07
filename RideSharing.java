
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RideSharing {

    static ArrayList<String> users = new ArrayList<>();
    static ArrayList<String> passwords = new ArrayList<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Ride Sharing System");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Ride Sharing System");
        title.setBounds(90, 30, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(120, 90, 150, 40);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(120, 150, 150, 40);

        frame.add(title);
        frame.add(registerButton);
        frame.add(loginButton);

        registerButton.addActionListener(e -> openRegisterWindow());
        loginButton.addActionListener(e -> openLoginWindow());

        frame.setVisible(true);
    }

    public static void openRegisterWindow() {

        JFrame registerFrame = new JFrame("Register");
        registerFrame.setSize(400, 300);
        registerFrame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(120, 30, 200, 25);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30, 80, 100, 25);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(120, 80, 200, 25);

        JButton createButton = new JButton("Create Account");
        createButton.setBounds(120, 140, 150, 35);

        createButton.addActionListener(e -> {

            String name = nameField.getText();
            String password = new String(passwordField.getPassword());

            if(name.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(registerFrame,
                        "Please fill all fields");

            } else {

                users.add(name);
                passwords.add(password);

                JOptionPane.showMessageDialog(registerFrame,
                        "Account Created Successfully");
            }
        });

        registerFrame.add(nameLabel);
        registerFrame.add(nameField);
        registerFrame.add(passwordLabel);
        registerFrame.add(passwordField);
        registerFrame.add(createButton);

        registerFrame.setVisible(true);
    }

    public static void openLoginWindow() {

        JFrame loginFrame = new JFrame("Login");
        loginFrame.setSize(400, 300);
        loginFrame.setLayout(null);

        JLabel userLabel = new JLabel("Name:");
        userLabel.setBounds(30, 30, 100, 25);

        JTextField userField = new JTextField();
        userField.setBounds(120, 30, 200, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 80, 100, 25);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(120, 80, 200, 25);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 140, 150, 35);

        loginBtn.addActionListener(e -> {

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            boolean found = false;

            for(int i = 0; i < users.size(); i++) {

                if(users.get(i).equals(user)
                        && passwords.get(i).equals(pass)) {

                    found = true;
                    break;
                }
            }

            if(found) {

                JOptionPane.showMessageDialog(loginFrame,
                        "Login Successful");

                openRideWindow(user);

            } else {

                JOptionPane.showMessageDialog(loginFrame,
                        "Invalid Username or Password");
            }
        });

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(loginBtn);

        loginFrame.setVisible(true);
    }

    public static void openRideWindow(String username) {

        JFrame rideFrame = new JFrame("Request Ride");
        rideFrame.setSize(550, 400);
        rideFrame.setLayout(null);

        JLabel welcome = new JLabel("Welcome " + username);
        welcome.setBounds(20, 20, 250, 25);

        JLabel pickupLabel = new JLabel("Pickup:");
        pickupLabel.setBounds(20, 70, 100, 25);

        JTextField pickupField = new JTextField();
        pickupField.setBounds(120, 70, 250, 25);

        JLabel destinationLabel = new JLabel("Destination:");
        destinationLabel.setBounds(20, 120, 100, 25);

        JTextField destinationField = new JTextField();
        destinationField.setBounds(120, 120, 250, 25);

        String[] drivers = {
                "Ahmed",
                "Mohammed",
                "Khalid",
                "Fahad"
        };

        JComboBox<String> driverBox =
                new JComboBox<>(drivers);

        driverBox.setBounds(120, 170, 250, 25);

        JButton confirmButton =
                new JButton("Confirm Ride");

        confirmButton.setBounds(120, 220, 150, 35);

        JButton paymentButton =
                new JButton("Pay Now");

        paymentButton.setBounds(300, 220, 150, 35);

        JButton completeButton =
                new JButton("Complete Ride");

        completeButton.setBounds(210, 280, 150, 35);

        confirmButton.addActionListener(e -> {

            if(pickupField.getText().isEmpty()
                    || destinationField.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        rideFrame,
                        "Please enter trip details");

            } else {

                JOptionPane.showMessageDialog(
                        rideFrame,
                        "Ride Confirmed with Driver: "
                                + driverBox.getSelectedItem());
            }
        });

        paymentButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    rideFrame,
                    "Trip Cost: 50 SAR\nPayment Successful");
        });

        completeButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    rideFrame,
                    "Trip Completed Successfully");
        });

        rideFrame.add(welcome);
        rideFrame.add(pickupLabel);
        rideFrame.add(pickupField);
        rideFrame.add(destinationLabel);
        rideFrame.add(destinationField);
        rideFrame.add(driverBox);
        rideFrame.add(confirmButton);
        rideFrame.add(paymentButton);
        rideFrame.add(completeButton);

        rideFrame.setVisible(true);
    }
}


