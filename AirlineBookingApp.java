
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AirlineBookingApp extends JFrame {

    public AirlineBookingApp() {
        setTitle("Airline Booking System");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 1));

        // Create buttons
        JButton registerButton = new JButton("Register");
        JButton bookButton = new JButton("Book a Flight");
        JButton checkInButton = new JButton("Check-In");
        JButton helpButton = new JButton("Help");

        // Add buttons to the panel
        mainPanel.add(registerButton);
        mainPanel.add(bookButton);
        mainPanel.add(checkInButton);
        mainPanel.add(helpButton);
        add(mainPanel, BorderLayout.CENTER);

        // Button listeners
        registerButton.addActionListener(new ActionHandler(this, "register"));
        bookButton.addActionListener(new ActionHandler(this, "book"));
        checkInButton.addActionListener(new ActionHandler(this, "checkIn"));
        helpButton.addActionListener(e -> showHelpDialog());

        setVisible(true);
    }

    private void showHelpDialog() {
        String helpMessage = "For help, please contact:\n- support@example.com\n- feedback@example.com";
        JTextArea helpTextArea = new JTextArea(helpMessage);
        helpTextArea.setEditable(false);
        JOptionPane.showMessageDialog(this, helpTextArea, "Help", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AirlineBookingApp::new);
    }
}

class ActionHandler implements ActionListener {
    private final AirlineBookingApp app;
    private final String actionType;

    public ActionHandler(AirlineBookingApp app, String actionType) {
        this.app = app;
        this.actionType = actionType;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (actionType) {
            case "register":
                performRegistration();
                break;
            case "book":
                performBooking();
                break;
            case "checkIn":
                performCheckIn();
                break;
        }
    }

    private void performRegistration() {
        JFrame registrationFrame = new JFrame("Registration");
        registrationFrame.setSize(400, 700);
        registrationFrame.setLayout(new GridLayout(0, 2));

        JTextField nameField = new JTextField();
        JTextField lnameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField mobileField = new JTextField();
        JTextField dobField = new JTextField();
        JTextField passportField = new JTextField();
        JTextField nationalityField = new JTextField();
        JTextField passportExpiryField = new JTextField();
        JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        JTextField destinationField = new JTextField();


registrationFrame.add(new JLabel("First Name:"));
        registrationFrame.add(nameField);
        registrationFrame.add(new JLabel("Last Name:"));
        registrationFrame.add(lnameField);
        registrationFrame.add(new JLabel("Email:"));
        registrationFrame.add(emailField);
        registrationFrame.add(new JLabel("Mobile Number:"));
        registrationFrame.add(mobileField);
        registrationFrame.add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        registrationFrame.add(dobField);
        registrationFrame.add(new JLabel("Passport Number:"));
        registrationFrame.add(passportField);
        registrationFrame.add(new JLabel("Nationality:"));
        registrationFrame.add(nationalityField);
        registrationFrame.add(new JLabel("Passport Expiry Date (YYYY-MM-DD):"));
        registrationFrame.add(passportExpiryField);
        registrationFrame.add(new JLabel("Select Gender:"));
        registrationFrame.add(genderComboBox);
        registrationFrame.add(new JLabel("Final Destination:"));
        registrationFrame.add(destinationField);

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e1 -> {
            try {
                validateRegistrationInput(nameField, lnameField, emailField, mobileField,
                        dobField, passportField, nationalityField, passportExpiryField);
                JOptionPane.showMessageDialog(registrationFrame, "Registration successful!");
                registrationFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(registrationFrame, "Error: " + ex.getMessage());
            }
        });

        JButton returnButton = new JButton("Return");
        returnButton.addActionListener(e1 -> registrationFrame.dispose());

        registrationFrame.add(submitButton);
        registrationFrame.add(returnButton);
        registrationFrame.setVisible(true);
    }

    private void validateRegistrationInput(JTextField nameField, JTextField lnameField,
                                           JTextField emailField, JTextField mobileField,
                                           JTextField dobField, JTextField passportField,
                                           JTextField nationalityField, JTextField passportExpiryField) throws Exception {
        if (nameField.getText().isEmpty()  lnameField.getText().isEmpty()  emailField.getText().isEmpty() 
                mobileField.getText().isEmpty()  dobField.getText().isEmpty()  passportField.getText().isEmpty()


nationalityField.getText().void isEmpty() {
            throw new Exception("All fields are required.");
        }
    }

    private void performBooking() {
        JFrame bookingFrame = new JFrame("Book a Flight");
        bookingFrame.setSize(400, 600);
        bookingFrame.setLayout(new GridLayout(0, 2));

        JTextField departureField = new JTextField("Addis Ababa | ADD");
        JTextField destinationField = new JTextField();
        JTextField departureDateField = new JTextField();
        JTextField returnDateField = new JTextField();
        JTextField passengersField = new JTextField("1 Passenger");
        JComboBox<String> tripTypeComboBox = new JComboBox<>(new String[]{"Round Trip", "One-Way", "Multicity", "Stopover"});

        bookingFrame.add(new JLabel("Trip Type:"));
        bookingFrame.add(tripTypeComboBox);
        bookingFrame.add(new JLabel("Departure:"));
        bookingFrame.add(departureField);
        bookingFrame.add(new JLabel("Destination:"));
        bookingFrame.add(destinationField);
        bookingFrame.add(new JLabel("Departure Date (YYYY-MM-DD):"));
        bookingFrame.add(departureDateField);
        bookingFrame.add(new JLabel("Return Date (YYYY-MM-DD):"));
        bookingFrame.add(returnDateField);
        bookingFrame.add(new JLabel("Passengers:"));
        bookingFrame.add(passengersField);

        JButton submitButton = new JButton("Book Flight");
        submitButton.addActionListener(e1 -> {
            try {
                validateBookingInput(destinationField, departureDateField);
                JOptionPane.showMessageDialog(bookingFrame, "Flight booked successfully!");
                bookingFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(bookingFrame, "Error: " + ex.getMessage());
            }
        });

        JButton returnButton = new JButton("Return");
        returnButton.addActionListener(e1 -> bookingFrame.dispose());

        bookingFrame.add(submitButton);
        bookingFrame.add(returnButton);
        bookingFrame.setVisible(true);
    }

    private void validateBookingInput(JTextField destinationField, JTextField departureDateField) throws Exception {
        if (destinationField.getText().isEmpty()  departureDateField.getText().isEmpty()) {
            throw new Exception("Destination and Departure Date are required.");
        }
    }

    private void performCheckIn() {
        JFrame checkInFrame = new JFrame("Check-In");
        checkInFrame.setSize(400, 400);
        checkInFrame.setLayout(new GridLayout(0, 2));

        JTextField bookingRefField = new JTextField();
        JTextField lastNameField = new JTextField();

        checkInFrame.add(new JLabel("Booking Reference:"));
        checkInFrame.add(bookingRefField);
        checkInFrame.add(new JLabel("Last Name:"));
        checkInFrame.add(lastNameField);

        JButton checkInButton = new JButton("Check-In");
        checkInButton.addActionListener(e1 -> {
            try {
                validateCheckInInput(bookingRefField, lastNameField);
                JOptionPane.showMessageDialog(checkInFrame, "Check-In successful!");
                checkInFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(checkInFrame, "Error: " + ex.getMessage());
            }
        });

        JButton returnButton = new JButton("Return");
        returnButton.addActionListener(e1 -> checkInFrame.dispose());

        checkInFrame.add(checkInButton);
        checkInFrame.add(returnButton);
        checkInFrame.setVisible(true);
    }

    private void validateCheckInInput(JTextField bookingRefField, JTextField lastNameField) throws Exception {
        if (bookingRefField.getText().isEmpty() || lastNameField.getText().isEmpty()) {
            throw new Exception("Booking Reference and Last Name are required.");
        }
    }
}