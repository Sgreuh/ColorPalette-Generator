import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ColorPaletteGenerator extends JFrame {
    private JPanel palettePanel;
    private JButton generateBtn;
    private JTextArea hexArea;
    private Color[] palette;

    public ColorPaletteGenerator() {
        setTitle("Color Palette Generator");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        palettePanel = new JPanel(new GridLayout(1, 5, 10, 10));
        hexArea = new JTextArea(3, 50);
        hexArea.setEditable(false);
        generateBtn = new JButton("Generate Palette");
        generateBtn.addActionListener(e -> generatePalette());
        add(palettePanel, BorderLayout.CENTER);
        JPanel top = new JPanel();
        top.add(generateBtn);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(hexArea), BorderLayout.SOUTH);
        generatePalette();
        setVisible(true);
    }

    private void generatePalette() {
        palettePanel.removeAll();
        palette = new Color[5];
        StringBuilder hexCodes = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            palette[i] = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
            JPanel colorPanel = new JPanel();
            colorPanel.setBackground(palette[i]);
            colorPanel.setPreferredSize(new Dimension(100, 100));
            colorPanel.setToolTipText(toHex(palette[i]));
            palettePanel.add(colorPanel);
            hexCodes.append(toHex(palette[i])).append(" ");
        }
        hexArea.setText("Hex Codes: " + hexCodes.toString());
        palettePanel.revalidate();
        palettePanel.repaint();
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X", c.getRed(), c.getGreen(), c.getBlue());
    }

    public static void main(String[] args) {
        new ColorPaletteGenerator();
    }
}