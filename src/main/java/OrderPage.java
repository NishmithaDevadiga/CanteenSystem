import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

// OrderPage class
public class OrderPage extends JFrame {

    JCheckBox[] items; // Checkbox for items
    JTextField[] qty; // Quantity fields
    JLabel totalLabel; // Display total
    JButton orderBtn; // Place order button

    String username; // Logged-in user

    // Item names
    String itemNames[] = {
        "Idli", "Coffee", "Sandwich", "Dosa", "Tea",
        "Vada", "Pongal", "Upma", "Poori", "Chapati",
        "Fried Rice", "Veg Biryani", "Noodles", "Burger", "Pizza",
        "Juice", "Cold Coffee"
    };

    // Prices
    int prices[] = {
        30, 20, 50, 40, 15,
        25, 35, 30, 45, 20,
        80, 90, 70, 60, 120,
        25, 40
    };

    // Constructor
    public OrderPage(String user) {
        this.username = user;

        setTitle("Order Page");
        setSize(500, 600);
        setLayout(new GridLayout(itemNames.length + 3, 3, 10, 10));
        setLocationRelativeTo(null);

        // Table headers
        add(new JLabel("Item"));
        add(new JLabel("Select"));
        add(new JLabel("Qty"));

        items = new JCheckBox[itemNames.length];
        qty = new JTextField[itemNames.length];

        // Create UI dynamically
        for (int i = 0; i < itemNames.length; i++) {
            items[i] = new JCheckBox(itemNames[i] + " (" + prices[i] + ")");
            qty[i] = new JTextField("0");

            add(new JLabel(itemNames[i]));
            add(items[i]);
            add(qty[i]);
        }

        totalLabel = new JLabel("Total: 0"); // Total display
        add(new JLabel(""));
        add(totalLabel);

        orderBtn = new JButton("Place Order"); // Button
        add(new JLabel(""));
        add(orderBtn);

        // Auto update total
        ActionListener updateTotal = e -> calculateTotal();

        for (int i = 0; i < items.length; i++) {
            items[i].addActionListener(updateTotal);

            qty[i].addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e) {
                    calculateTotal(); // Update on typing
                }
            });
        }

        orderBtn.addActionListener(e -> placeOrder());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // Calculate total price
    void calculateTotal() {
        int total = 0;

        try {
            for (int i = 0; i < items.length; i++) {
                if (items[i].isSelected()) {
                    int q = Integer.parseInt(qty[i].getText());
                    total += prices[i] * q;
                }
            }
            totalLabel.setText("Total: " + total);
        } catch (Exception e) {
            totalLabel.setText("Total: 0");
        }
    }

    // Place order
    void placeOrder() {
        try {
            int total = 0;
            String receipt = "Receipt:\n";

            for (int i = 0; i < items.length; i++) {
                if (items[i].isSelected()) {
                    int q = Integer.parseInt(qty[i].getText());

                    if (q <= 0) continue;

                    total += prices[i] * q;
                    receipt += itemNames[i] + " x" + q + "\n";

                    updateStock(itemNames[i], q); // Update stock
                }
            }

            // If nothing selected
            if (total == 0) {
                JOptionPane.showMessageDialog(this, "Please select at least one item!");
                return;
            }

            double tax = total * 0.05;
            double finalTotal = total + tax;

            receipt += "\nTotal: " + total;
            receipt += "\nTax: " + tax;
            receipt += "\nFinal: " + finalTotal;

            // Show receipt
            JOptionPane.showMessageDialog(this, receipt + "\n\nOrder Placed Successfully!");

            // Save order to DB
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/canteen", "root", ""
            );

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO orders (student_id, total) VALUES (?,?)"
            );

            pst.setString(1, username);
            pst.setDouble(2, finalTotal);
            pst.executeUpdate();

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex);
        }
    }

    // Update stock in database
    void updateStock(String item, int qty) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/canteen", "root", ""
            );

            PreparedStatement pst = con.prepareStatement(
                "UPDATE items SET stock = stock - ? WHERE name = ?"
            );

            pst.setInt(1, qty);
            pst.setString(2, item);
            pst.executeUpdate();

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}