import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MenuUI extends JFrame {

    private final JTextArea textArea;
    private final JMenuItem greenItem;

    private final Random rand = new Random();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public MenuUI() {
        super("Menu UI");

        // Text box
        textArea = new JTextArea(12, 40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);

        // Top menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem dateTimeItem = new JMenuItem("1) Print date and time");
        JMenuItem saveItem = new JMenuItem("2) Save text box to log.txt");
        greenItem = new JMenuItem("3) Random green background");
        JMenuItem exitItem = new JMenuItem("4) Exit");

        dateTimeItem.addActionListener(e -> printDateTime());
        saveItem.addActionListener(e -> saveToFile());
        greenItem.addActionListener(e -> randomGreenBackground());
        exitItem.addActionListener(e -> System.exit(0));

        menu.add(dateTimeItem);
        menu.add(saveItem);
        menu.add(greenItem);
        menu.addSeparator();
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Layout
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void printDateTime() {
        String now = LocalDateTime.now().format(fmt);
        if (!textArea.getText().isEmpty() && !textArea.getText().endsWith("\n")) {
            textArea.append("\n");
        }
        textArea.append(now + "\n");
    }

    private void saveToFile() {
        try {
            String contents = textArea.getText();
            Files.write(Path.of("log.txt"), contents.getBytes(StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(this, "Saved to log.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to write log.txt\n" + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void randomGreenBackground() {
        // Green is around 120 degrees on the hue wheel.
        // Pick a random hue near green so it still looks green.
        float hueMin = 100f / 360f;
        float hueMax = 140f / 360f;
        float hue = hueMin + rand.nextFloat() * (hueMax - hueMin);

        float saturation = 0.85f;
        float brightness = 0.90f;

        Color c = Color.getHSBColor(hue, saturation, brightness);
        getContentPane().setBackground(c);

        // Update menu item text to show the color used for THIS click
        String hex = String.format("#%02X%02X%02X", c.getRed(), c.getGreen(), c.getBlue());
        greenItem.setText("3) Random green background (" + hex + ")");
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuUI::new);
    }
}
