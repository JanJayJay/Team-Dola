import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

// Abstract parent class for school members.
abstract class SchoolMember {
    private final String name;
    private final String cardId;

    public SchoolMember(String name, String cardId) {
        this.name = name;
        this.cardId = cardId;
    }

    public String getName() { return name; }
    public String getCardId() { return cardId; }
    public abstract String getRole();
}

// Student inherits from SchoolMember.
class Student extends SchoolMember {
    private final String section;

    public Student(String name, String cardId, String section) {
        super(name, cardId);
        this.section = section;
    }

    @Override
    public String getRole() {
        return "Student - " + section;
    }
}

// Staff also inherits from SchoolMember.
class Staff extends SchoolMember {
    private final String position;

    public Staff(String name, String cardId, String position) {
        super(name, cardId);
        this.position = position;
    }

    @Override
    public String getRole() {
        return "Staff - " + position;
    }
}

// Main application window.
public class SchoolAttendanceApp extends JFrame {
    private final JTextField cardIdField = new JTextField();
    private final DefaultListModel<String> attendanceList = new DefaultListModel<>();
    private final Map<String, SchoolMember> registeredMembers = new HashMap<>();

    public SchoolAttendanceApp() {
        setTitle("Team Dola - Scan In, School's In!");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        registeredMembers.put("STU001", new Student("Alex Santos", "STU001", "BSIT 1A"));
        registeredMembers.put("STU002", new Student("Jamie Cruz", "STU002", "BSIT 1A"));
        registeredMembers.put("STF001", new Staff("Morgan Reyes", "STF001", "Teacher"));

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        topPanel.add(new JLabel("Enter or scan an RFID card ID:"));
        topPanel.add(cardIdField);
        topPanel.add(new JLabel("Sample IDs: STU001, STU002, STF001"));

        JButton scanButton = new JButton("Scan Card");
        topPanel.add(scanButton);

        JList<String> attendanceDisplay = new JList<>(attendanceList);
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(attendanceDisplay), BorderLayout.CENTER);

        scanButton.addActionListener(event -> recordAttendance());
        cardIdField.addActionListener(event -> recordAttendance());
    }

    private void recordAttendance() {
        String cardId = cardIdField.getText().trim().toUpperCase();

        if (cardId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an RFID card ID.");
            return;
        }

        SchoolMember member = registeredMembers.get(cardId);
        if (member == null) {
            JOptionPane.showMessageDialog(this, "This card ID is not registered.");
            cardIdField.setText("");
            return;
        }

        String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a"));
        // Polymorphism: getRole() uses the actual member type.
        String record = time + " | " + member.getName()
                + " | " + member.getRole()
                + " | Card ID: " + member.getCardId();

        attendanceList.addElement(record);
        cardIdField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SchoolAttendanceApp app = new SchoolAttendanceApp();
            app.setVisible(true);
        });
    }
}
