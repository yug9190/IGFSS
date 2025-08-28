package client;

import java.awt.*;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import net.*;

public class IGFSSClientGUI extends JFrame {
    private final String host;
    private final int port;
    private JTable table;
    private DefaultTableModel tableModel;

    // Color animation variables
    private float hue = 0f;  // start hue

    public IGFSSClientGUI(String host, int port) {
        this.host = host;
        this.port = port;
        setTitle("Intergenerational Family Support System (IGFSS)");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        String[] cols = {"FIDN", "Spouse 1", "Spouse 2", "Type", "Address"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons Panel
        JPanel panel = new JPanel(new GridLayout(1, 4));
        JButton btnOlder = new JButton("Register Older Couple");
        JButton btnYoung = new JButton("Register Young Family");
        JButton btnList = new JButton("View FIDN List");
        JButton btnDetails = new JButton("Get Details");

        panel.add(btnOlder);
        panel.add(btnYoung);
        panel.add(btnList);
        panel.add(btnDetails);

        add(panel, BorderLayout.NORTH);

        // Button actions
        btnOlder.addActionListener(e -> registerOlder());
        btnYoung.addActionListener(e -> registerYoung());
        btnList.addActionListener(e -> listFidn());
        btnDetails.addActionListener(e -> getDetails());

       
        Timer timer = new Timer(100, e -> {
            hue += 0.01f; // slow increment
            if (hue > 1) hue = 0; 
            Color bg = Color.getHSBColor(hue, 0.3f, 1f);
            getContentPane().setBackground(bg);
            panel.setBackground(bg);
        });
        timer.start();

        setVisible(true);
    }

    // Method to send request to server and get response
    private Response send(Request req) throws Exception {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in  = new ObjectInputStream(socket.getInputStream())) {
            out.writeObject(req);
            out.flush();
            return (Response) in.readObject();
        }
    }

    // Register Older Couple
    private void registerOlder() {
        JTextField name1 = new JTextField();
        JTextField phone1 = new JTextField();
        JTextField email1 = new JTextField();
        JTextField name2 = new JTextField();
        JTextField phone2 = new JTextField();
        JTextField email2 = new JTextField();
        JTextField addr = new JTextField();
        JTextField years = new JTextField();

        Object[] fields = {
                "Spouse 1 Name:", name1,
                "Spouse 1 Phone:", phone1,
                "Spouse 1 Email:", email1,
                "Spouse 2 Name:", name2,
                "Spouse 2 Phone:", phone2,
                "Spouse 2 Email:", email2,
                "Address:", addr,
                "Years Married (>=20):", years
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Register Older Couple", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Person s1 = new Person(name1.getText(), phone1.getText(), email1.getText());
                Person s2 = new Person(name2.getText(), phone2.getText(), email2.getText());
                OlderCouple oc = new OlderCouple(0, addr.getText(), s1, s2, Integer.parseInt(years.getText()));
                Response resp = send(new Request(RequestType.REGISTER_OLDER, oc));
                JOptionPane.showMessageDialog(this, resp.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    // Register Young Family
    private void registerYoung() {
        JTextField name1 = new JTextField();
        JTextField phone1 = new JTextField();
        JTextField email1 = new JTextField();
        JTextField name2 = new JTextField();
        JTextField phone2 = new JTextField();
        JTextField email2 = new JTextField();
        JTextField addr = new JTextField();
        JTextField numChildren = new JTextField();

        Object[] fields = {
                "Spouse 1 Name:", name1,
                "Spouse 1 Phone:", phone1,
                "Spouse 1 Email:", email1,
                "Spouse 2 Name:", name2,
                "Spouse 2 Phone:", phone2,
                "Spouse 2 Email:", email2,
                "Address:", addr,
                "Number of Children (0-4):", numChildren
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Register Young Family", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Person s1 = new Person(name1.getText(), phone1.getText(), email1.getText());
                Person s2 = new Person(name2.getText(), phone2.getText(), email2.getText());
                int n = Integer.parseInt(numChildren.getText());
                n = Math.max(0, Math.min(4, n));
                List<Child> kids = new ArrayList<>();
                for (int i = 1; i <= n; i++) {
                    JTextField g = new JTextField();
                    JTextField a = new JTextField();
                    Object[] cfields = {"Child " + i + " Gender:", g, "Age:", a};
                    JOptionPane.showConfirmDialog(this, cfields, "Child " + i, JOptionPane.OK_CANCEL_OPTION);
                    kids.add(new Child(g.getText(), Integer.parseInt(a.getText())));
                }
                YoungFamily yf = new YoungFamily(0, addr.getText(), s1, s2, kids);
                Response resp = send(new Request(RequestType.REGISTER_YOUNG, yf));
                JOptionPane.showMessageDialog(this, resp.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    // Show list of FIDNs only
    private void listFidn() {
        try {
            Response resp = send(new Request(RequestType.LIST_FIDN, null));
            JOptionPane.showMessageDialog(this, "FIDNs: " + resp.getData());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // Get full details and show them in table
    private void getDetails() {
        String fidnStr = JOptionPane.showInputDialog(this, "Enter FIDN:");
        try {
            int fidn = Integer.parseInt(fidnStr);
            Response resp = send(new Request(RequestType.GET_DETAILS, fidn));

            if (resp.isSuccess()) {
                // Here assuming server sends list of String[] (multiple records)
                List<String[]> detailsList = (List<String[]>) resp.getData();

                // Clear old table data
                tableModel.setRowCount(0);

                // Add each record to table
                for (String[] details : detailsList) {
                    tableModel.addRow(new Object[]{fidn, details[0], details[1], details[2], details[3]});
                }
            } else {
                JOptionPane.showMessageDialog(this, resp.getMessage());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        String host = (args.length > 0) ? args[0] : "localhost";
        int port = (args.length > 1) ? Integer.parseInt(args[1]) : 5555;
        SwingUtilities.invokeLater(() -> new IGFSSClientGUI(host, port));
    }
}
