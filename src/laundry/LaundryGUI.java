package laundry;

import javax.swing.*;
import java.awt.*;

public class LaundryGUI extends JFrame {

    private JLabel washerLabel;
    private JLabel dryerLabel;
    private JLabel paymentLabel;
    private JLabel customerLabel;
    private JLabel queueLabel;
    private JLabel statusLabel;
    private JButton startButton;

    public LaundryGUI() {

        setTitle("Smart Laundry Facility");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(
                new BorderLayout(15, 15)
        );

        mainPanel.setBackground(
                new Color(245, 247, 250)
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        // Header panel
        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(
                new Color(35, 55, 85)
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 15, 20
                )
        );

        // Main title
        JLabel title = new JLabel(
                "Smart Laundry Facility"
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        title.setForeground(Color.WHITE);

        // Header subtitle
        JLabel subtitle = new JLabel(
                "Facility Management & Simulation Dashboard "
        );

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        subtitle.setForeground(
                new Color(220, 225, 235)
        );

        header.add(
                title,
                BorderLayout.NORTH
        );

        header.add(
                subtitle,
                BorderLayout.SOUTH
        );

        mainPanel.add(
                header,
                BorderLayout.NORTH
        );

        // Resource panel
        JPanel resourcePanel = new JPanel(
                new GridLayout(5, 1, 10, 10)
        );

        resourcePanel.setBackground(
                new Color(245, 247, 250)
        );

        // Create resource information labels
        washerLabel = createLabel(
                "Washing Machines: 0 / 6"
        );

        dryerLabel = createLabel(
                "Dryers: 0 / 4"
        );

        paymentLabel = createLabel(
                "Payment Kiosks: 0 / 2"
        );

        customerLabel = createLabel(
                "Customers Served: 0 / 50"
        );

        queueLabel = createLabel(
                "Payment Queue: 0"
        );

        // Add resource labels to the panel
        resourcePanel.add(washerLabel);
        resourcePanel.add(dryerLabel);
        resourcePanel.add(paymentLabel);
        resourcePanel.add(customerLabel);
        resourcePanel.add(queueLabel);

        mainPanel.add(
                resourcePanel,
                BorderLayout.CENTER
        );

        // Bottom panel for status and button
        JPanel bottom = new JPanel(
                new BorderLayout(10, 10)
        );

        bottom.setBackground(
                new Color(245, 247, 250)
        );

        // Status panel
        JPanel statusPanel = new JPanel(
                new BorderLayout(5, 5)
        );

        statusPanel.setBackground(Color.WHITE);

        statusPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 215, 220)
                        ),
                        BorderFactory.createEmptyBorder(
                                10, 12, 10, 12
                        )
                )
        );

        // Status title
        JLabel statusTitle = new JLabel(
                "Status"
        );

        statusTitle.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        // Current simulation status
        statusLabel = new JLabel(
                "Simulation is ready..."
        );

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        statusPanel.add(
                statusTitle,
                BorderLayout.NORTH
        );

        statusPanel.add(
                statusLabel,
                BorderLayout.CENTER
        );

        bottom.add(
                statusPanel,
                BorderLayout.CENTER
        );

        // Start simulation button
        startButton = new JButton(
                "Start Simulation"
        );

        startButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        startButton.setForeground(Color.WHITE);

        startButton.setBackground(
                new Color(40, 167, 69)
        );

        startButton.setFocusPainted(false);

        // Action listener for start button
        startButton.addActionListener(e -> {

            // Disable button while simulation is running
            startButton.setEnabled(false);

            updateStatus(
                    "Simulation is running..."
            );

            // Run simulation in a separate thread
            // so the GUI does not freeze
            new Thread(() -> {

                Main.main(new String[0]);

                // Update GUI after simulation finishes
                SwingUtilities.invokeLater(() -> {

                    startButton.setEnabled(true);

                    updateStatus(
                            "Simulation completed."
                    );
                });

            }).start();
        });

        bottom.add(
                startButton,
                BorderLayout.SOUTH
        );

        mainPanel.add(
                bottom,
                BorderLayout.SOUTH
        );

        // Add main panel to the window
        add(mainPanel);

        // Display the GUI
        setVisible(true);
    }

    // Create a common style for resource labels
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(
                text,
                SwingConstants.CENTER
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        label.setForeground(
                new Color(45, 55, 65)
        );

        label.setBackground(Color.WHITE);

        label.setOpaque(true);

        label.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 220, 225)
                        ),
                        BorderFactory.createEmptyBorder(
                                10, 10, 10, 10
                        )
                )
        );

        return label;
    }

    // Update washing machine information safely on the Event Dispatch Thread
    public void updateWashers(int current) {
        SwingUtilities.invokeLater(() ->
                washerLabel.setText(
                        "Washing Machines: "
                                + current + " / 6"
                )
        );
    }

    // Update dryer information
    public void updateDryers(int current) {

        SwingUtilities.invokeLater(() ->
                dryerLabel.setText(
                        "Dryers: "
                                + current + " / 4"
                )
        );
    }

    // Update payment kiosk information
    public void updatePaymentKiosks(int current) {

        SwingUtilities.invokeLater(() ->
                paymentLabel.setText(
                        "Payment Kiosks: "
                                + current + " / 2"
                )
        );
    }

    // Update customers served
    public void updateCustomers(int current) {

        SwingUtilities.invokeLater(() ->
                customerLabel.setText(
                        "Customers Served: "
                                + current + " / 50"
                )
        );
    }

    // Update payment queue
    public void updatePaymentQueue(int current) {

        SwingUtilities.invokeLater(() ->
                queueLabel.setText(
                        "Payment Queue: "
                                + current
                )
        );
    }

    // Update current simulation status
    public void updateStatus(String status) {

        SwingUtilities.invokeLater(() ->
                statusLabel.setText(status)
        );
    }

    // Main method to run the GUI
    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                LaundryGUI::new
        );
    }
}