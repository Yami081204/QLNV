package main;

import ui.EmployeeManagementUI;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        configureLookAndFeel();
        SwingUtilities.invokeLater(() ->
                new EmployeeManagementUI().setVisible(true));
    }

    private static void configureLookAndFeel() {
        try {
            UIManager.put("nimbusBase", new Color(0xE8, 0xED, 0xF4));
            UIManager.put("nimbusBlueGrey", new Color(0xB4, 0xBC, 0xCA));
            UIManager.put("control", new Color(0xFF, 0xFF, 0xFF));
            UIManager.put("text", new Color(0x1E, 0x29, 0x3B));
            UIManager.put("nimbusFocus", new Color(0x0D, 0x94, 0x88));
            UIManager.put("nimbusSelectionBackground", new Color(0x2D, 0xD4, 0xBF));
            UIManager.put("nimbusSelection", new Color(0x0F, 0x76, 0x6E));
            UIManager.put("Table.alternateRowColor", new Color(0xF8, 0xFA, 0xFC));
            UIManager.put("Table.background", Color.WHITE);
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored2) { }
        }
    }
}
