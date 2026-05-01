package org.example;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            org.example.view.LoginFrame frame = new org.example.view.LoginFrame();
            frame.setVisible(true);
        });
    }
}