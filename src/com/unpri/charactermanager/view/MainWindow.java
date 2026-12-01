
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private JPanel mainPanel;
    private JLabel statsLabel;

    private CharacterManager manager;

    public MainWindow(CharacterManager manager) {

        super("Character Manager v0.6");

        this.manager = manager;

        initComponents();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setMinimumSize(new Dimension(650, 500));

        pack();

        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setLayout(new BorderLayout(10, 10));

        JPanel container = new JPanel(new BorderLayout(10, 10));

        container.setBackground(AppTheme.BG_MAIN);

        container.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // HEADER
        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER v0.6",
                JLabel.CENTER
        );

        titleLabel.setFont(AppTheme.FONT_TITLE);

        titleLabel.setForeground(AppTheme.TEXT_MAIN);

        titleLabel.setBackground(AppTheme.BG_STATUS);

        titleLabel.setOpaque(true);

        titleLabel.setBorder(AppTheme.PANEL_BORDER);

        container.add(titleLabel, BorderLayout.NORTH);

        // FORM INPUT
        CharacterFormPanel formPanel = new CharacterFormPanel(
                manager,
                this::refreshList
        );

        // PANEL TENGAH
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.setBackground(AppTheme.BG_MAIN);

        centerPanel.add(formPanel, BorderLayout.NORTH);

        // DAFTAR KARAKTER
        mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );

        mainPanel.setBackground(AppTheme.BG_MAIN);

        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setPreferredSize(new Dimension(600, 260));

        scrollPane.setBorder(AppTheme.PANEL_BORDER);

        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        container.add(centerPanel, BorderLayout.CENTER);

        // FOOTER
        statsLabel = new JLabel("", JLabel.CENTER);

        statsLabel.setFont(AppTheme.FONT_BODY);

        statsLabel.setForeground(AppTheme.TEXT_MAIN);

        statsLabel.setBackground(AppTheme.BG_STATUS);

        statsLabel.setOpaque(true);

        statsLabel.setBorder(AppTheme.PANEL_BORDER);

        container.add(statsLabel, BorderLayout.SOUTH);

        add(container, BorderLayout.CENTER);

        getContentPane().setBackground(AppTheme.BG_MAIN);

        refreshList();
    }

    // MEMPERBARUI DAFTAR KARAKTER
    public void refreshList() {

        mainPanel.removeAll();

        for (Character c : manager.getAllCharacters()) {

            JPanel card = new JPanel(new BorderLayout());

            card.setBackground(AppTheme.BG_CARD);

            card.setBorder(
                    AppTheme.borderFor(c.getType())
            );

            card.setOpaque(true);

            JLabel charLabel = new JLabel(
                    String.format(
                            "%s | Role: %s | Level: %d | HP: %d",
                            c.getName(),
                            c.getType(),
                            c.getLevel(),
                            c.getHitPoints()
                    )
            );

            charLabel.setFont(AppTheme.FONT_BODY);

            charLabel.setForeground(
                    AppTheme.colorFor(c.getType())
            );

            // LEVEL EMAS
            if (c.getLevel() >= 5) {

                charLabel.setForeground(AppTheme.GOLD);

                charLabel.setFont(AppTheme.FONT_GOLD);
            }

            charLabel.setToolTipText(
                    "Nama: " + c.getName()
                    + " | Role: " + c.getType()
                    + " | " + AppTheme.describe(c.getType())
                    + " | HP: " + c.getHitPoints()
            );

            card.add(charLabel, BorderLayout.CENTER);

            mainPanel.add(card);
        }

        // UPDATE STATISTIK
        statsLabel.setText(
                String.format(
                        "Total Karakter: %d / 20 | Rata-rata Level: %.2f",
                        manager.getTotalCharacters(),
                        manager.getAverageLevel()
                )
        );

        mainPanel.revalidate();

        mainPanel.repaint();
    }
}
