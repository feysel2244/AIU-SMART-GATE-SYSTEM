import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Timer;
import java.util.TimerTask;

// ==========================================
// OOP CONCEPT: INHERITANCE (PARENT CLASS)
// ==========================================
class Resident {
    protected String name;
    protected String id;
    protected String block;
    protected String room;

    public Resident(String name, String id, String block, String room) {
        this.name = name;
        this.id = id;
        this.block = block;
        this.room = room;
    }

    public String getDetails() {
        return "Resident: " + name + " (" + id + ")";
    }
}

// CHILD CLASS
class Student extends Resident {
    private String status;

    public Student(String name, String id, String block, String room, String status) {
        super(name, id, block, room);
        this.status = status;
    }

    // ==============================================
    // OOP CONCEPT: POLYMORPHISM (METHOD OVERRIDING)
    // ==============================================
    @Override
    public String getDetails() {
        return "  👤 STUDENT PROFILE DETAILS\n" +
                "  ──────────────────────────────────────────\n" +
                "  • Name    : " + name + "\n" +
                "  • ID      : " + id + "\n" +
                "  • Block   : " + block + "\n" +
                "  • Room    : " + room + "\n" +
                "  • Status  : " + status + "\n" +
                "  ──────────────────────────────────────────";
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}

// ==========================================
// MAIN CLASS WITH FLAT UI & DELAY TIMER
// ==========================================
public class AIUCurfewSystem extends JFrame {

    private Student[] studentDatabase;

    // Telegram Configuration API keys
    private final String BOT_TOKEN = "8820637120:AAFHW63CYv6EUe_1LcnToaLRdTei6sfv31M";
    private final String MY_CHAT_ID = "7851772965";

    // GUI Visual Components
    private JTextField idInputField;
    private JTextArea displayArea;
    private JButton checkButton;

    // Premium Color Palette
    private final Color COLOR_PRIMARY = new Color(31, 58, 86); // Deep Tech Blue
    private final Color COLOR_ACCENT = new Color(52, 152, 219); // Clean Electric Blue
    private final Color COLOR_BG_LIGHT = new Color(248, 249, 250); // Minimalist White/Gray
    private final Color COLOR_TEXT_DARK = new Color(44, 62, 80); // Charcoal Slate
    private final Color COLOR_TEXT_LIGHT = Color.WHITE;

    public AIUCurfewSystem() {
        initializeDatabase();

        // Frame Window Configuration
        setTitle("AIU Smart Hostel Curfew Controller");
        setSize(560, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_BG_LIGHT);
        setLayout(new BorderLayout(0, 0));

        // 1. HEADER PANEL
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(COLOR_PRIMARY);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titleLabel = new JLabel("AIU SMART HOSTEL SYSTEM");
        titleLabel.setForeground(COLOR_TEXT_LIGHT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("AUTOMATED CLOUD CURFEW VERIFICATION & ALERTS");
        subtitleLabel.setForeground(COLOR_ACCENT);
        subtitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        headerPanel.add(subtitleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // 2. CENTRAL CARD WORKSPACE
        JPanel centerCard = new JPanel(new GridBagLayout());
        centerCard.setBackground(COLOR_BG_LIGHT);
        centerCard.setBorder(new EmptyBorder(25, 30, 15, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel promptLabel = new JLabel("SCAN OR ENTER STUDENT MATRIX ID");
        promptLabel.setForeground(COLOR_TEXT_DARK);
        promptLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        centerCard.add(promptLabel, gbc);

        // Styled Input Box
        idInputField = new JTextField();
        idInputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        idInputField.setForeground(COLOR_TEXT_DARK);
        idInputField.setBackground(Color.WHITE);
        idInputField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(218, 223, 230), 2, true),
                new EmptyBorder(8, 12, 8, 12)));
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        centerCard.add(idInputField, gbc);

        // Flat Interactive Button
        checkButton = new JButton("RUN VERIFICATION SYSTEM");
        checkButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        checkButton.setBackground(COLOR_ACCENT);
        checkButton.setForeground(COLOR_TEXT_LIGHT);
        checkButton.setFocusPainted(false);
        checkButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        checkButton.setBorder(new EmptyBorder(12, 0, 12, 0));

        checkButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                checkButton.setBackground(COLOR_PRIMARY);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                checkButton.setBackground(COLOR_ACCENT);
            }
        });

        gbc.gridy = 2;
        gbc.weightx = 0.0;
        centerCard.add(checkButton, gbc);
        add(centerCard, BorderLayout.CENTER);

        // 3. SYSTEM LOG FRAME (BOTTOM PANEL)
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(COLOR_BG_LIGHT);
        bottomPanel.setBorder(new EmptyBorder(0, 30, 25, 30));

        displayArea = new JTextArea(12, 40);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        displayArea.setBackground(new Color(33, 37, 41)); // Dark Terminal Mode Look
        displayArea.setForeground(new Color(248, 249, 250));
        displayArea.setBorder(new EmptyBorder(12, 15, 12, 15));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(new LineBorder(new Color(44, 62, 80), 1, true));
        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // EVENT ACTION BINDINGS
        checkButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processCurfewCheck();
            }
        });

        idInputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processCurfewCheck();
            }
        });
    }

    private void initializeDatabase() {
        studentDatabase = new Student[3];
        studentDatabase[0] = new Student("Naeem Abbas", "AIU25102014", "Block C Hostel", "Room 4, First Floor",
                "OFF-CAMPUS");
        studentDatabase[1] = new Student("Sara Qateh", "AIU25102363", "Block A Hostel", "Room 12, Ground Floor",
                "OFF-CAMPUS");
        studentDatabase[2] = new Student("feysal Anwar", "AIU25102149", "Block B Hostel", "Room 8, Second Floor",
                "OFF-CAMPUS");
    }

    private void processCurfewCheck() {
        String inputId = idInputField.getText().trim();
        displayArea.setText("");

        if (inputId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Student ID key.", "Missing Input Data",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student foundStudent = null;

        // Loop array tracking execution
        for (int i = 0; i < studentDatabase.length; i++) {
            if (studentDatabase[i].getId().equalsIgnoreCase(inputId)) {
                foundStudent = studentDatabase[i];
                break;
            }
        }

        if (foundStudent != null) {
            displayArea.append(" [SYSTEM]: Connected to Internal Active Database Core...\n");
            displayArea.append(" [MATCH]: Student profile records matched successfully.\n\n");
            displayArea.append(foundStudent.getDetails() + "\n\n");
            displayArea.append(" ⏳ [EVALUATION]: Parsing curfew timeline metrics...\n");
            displayArea.append(" ⚠️ [ALERT]: Late arrival flagged! Curfew violation registered at 12:00 AM.\n");

            // Disable buttons during countdown so users can't trigger multiple alerts
            // simultaneously
            checkButton.setEnabled(false);
            idInputField.setEnabled(false);

            // Create variables for countdown operation
            final Student studentRef = foundStudent;
            final Timer countdownTimer = new Timer();

            countdownTimer.scheduleAtFixedRate(new TimerTask() {
                int secondsRemaining = 60;

                @Override
                public void run() {
                    // Swing utilities ensures UI updates cleanly from the background thread
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            if (secondsRemaining > 0) {
                                // Clear the last countdown line to cleanly display ticking seconds in place
                                String currentText = displayArea.getText();
                                int lastLineIdx = currentText.lastIndexOf(" ⏰ Sending alert in");
                                if (lastLineIdx != -1) {
                                    displayArea.setText(currentText.substring(0, lastLineIdx));
                                }
                                displayArea.append(" ⏰ Sending alert in " + secondsRemaining + " seconds...\n");
                                secondsRemaining--;
                            } else {
                                countdownTimer.cancel(); // Terminate the background thread
                                displayArea.append(
                                        "\n 📡 [NETWORK]: Establishing security tunnel connection to Telegram API...\n");

                                // Package and send the warning notification
                                String rawTelegramMsg = " 🔔 *AIU HOSTEL CURFEW ALERT* \n\n" +
                                        "🚨 *CURFEW VIOLATION DETECTED*\n\n" +
                                        "Student *" + studentRef.getName()
                                        + "* did not check in prior to the 12:00 AM deadline.\n\n" +
                                        studentRef.getDetails() + "\n\n" +
                                        "⚠️ *Action Required:* Please confirm the physical location and safety status of this resident.\n\n"
                                        +
                                        "_*System Source: AIU Smart Cloud Engine*_";

                                boolean networkSuccess = sendTelegramMessage(rawTelegramMsg);

                                if (networkSuccess) {
                                    displayArea.append(
                                            " ✅ [SUCCESS]: Cloud transmission completed! Notification pushed to Telegram bot.\n");
                                    JOptionPane.showMessageDialog(AIUCurfewSystem.this,
                                            "Curfew warning packet transmitted out to active security channels.",
                                            "Cloud Sync Success", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    displayArea.append(" ❌ [FAIL]: Connection Timeout. Remote transmission failed.\n");
                                    JOptionPane.showMessageDialog(AIUCurfewSystem.this,
                                            "External Telegram webhook node unreachable.", "Gateway Offline Error",
                                            JOptionPane.ERROR_MESSAGE);
                                }

                                // Re-enable user components
                                checkButton.setEnabled(true);
                                idInputField.setEnabled(true);
                            }
                        }
                    });
                }
            }, 0, 1000); // execute immediately, and repeat every 1000ms (1 second)

        } else {
            displayArea.append(" ❌ [DENIED]: Scanned Matrix ID key does not exist inside active data files.\n");
            JOptionPane.showMessageDialog(this, "Unregistered reference token cataloged.", "Database Query Miss",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean sendTelegramMessage(String message) {
        try {
            String encodedMessage = URLEncoder.encode(message, "UTF-8");
            String urlString = "https://api.telegram.org/bot" + BOT_TOKEN +
                    "/sendMessage?chat_id=" + MY_CHAT_ID +
                    "&text=" + encodedMessage + "&parse_mode=Markdown";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            return (conn.getResponseCode() == 200);
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        System.setProperty("awtext.loading", "true");
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AIUCurfewSystem().setVisible(true);
            }
        });
    }
}
