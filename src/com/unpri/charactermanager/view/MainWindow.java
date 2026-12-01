
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private JPanel mainPanel;
    private ArrayList<Character> characterList;
    private JLabel statsLabel;

    public MainWindow(ArrayList<Character> characterList) {

        super("Character Manager v0.4");

        this.characterList = characterList;

        initComponents();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(560, 380));
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setLayout(new BorderLayout(10, 10));

        // PANEL UTAMA
        JPanel container = new JPanel(new BorderLayout(10, 10));
        container.setBackground(AppTheme.BG_MAIN);
        container.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // HEADER
        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER",
                JLabel.CENTER
        );

        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.TEXT_MAIN);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(AppTheme.BG_STATUS);
        titleLabel.setBorder(AppTheme.PANEL_BORDER);

        container.add(titleLabel, BorderLayout.NORTH);

        // PANEL DAFTAR KARAKTER
        mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );

        mainPanel.setBackground(AppTheme.BG_MAIN);

        double totalLevel = 0;

        for (Character c : characterList) {

            JPanel card = new JPanel(new BorderLayout());

            card.setBackground(AppTheme.BG_CARD);
            card.setBorder(AppTheme.borderFor(c.getType()));
            card.setOpaque(true);

            // INFORMASI KARAKTER
            String info = String.format(
                    "%s | Role: %s | Level: %d | HP: %d",
                    c.getName(),
                    c.getType(),
                    c.getLevel(),
                    c.getHitPoints()
            );

            JLabel charLabel = new JLabel(info);

            charLabel.setForeground(
                    AppTheme.colorFor(c.getType())
            );

            charLabel.setFont(AppTheme.FONT_BODY);

            // MINI CHALLENGE LEVEL >= 5
            if (c.getLevel() >= 5) {

                charLabel.setForeground(AppTheme.GOLD);
                charLabel.setFont(AppTheme.FONT_GOLD);

            }

            // PROPERTI TAMBAHAN 1: TOOLTIP
            charLabel.setToolTipText(
                    "Nama: " + c.getName()
                    + " | Role: " + c.getType()
                    + " | " + AppTheme.describe(c.getType())
                    + " | HP: " + c.getHitPoints()
            );

            card.add(charLabel, BorderLayout.CENTER);

            mainPanel.add(card);

            totalLevel += c.getLevel();
        }

        // SCROLL PANE
        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setBackground(AppTheme.BG_MAIN);
        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);
        scrollPane.setBorder(AppTheme.PANEL_BORDER);
        scrollPane.setPreferredSize(new Dimension(520, 280));

        container.add(scrollPane, BorderLayout.CENTER);

        // FOOTER STATISTIK
        double avgLevel = characterList.isEmpty()
                ? 0.0
                : totalLevel / characterList.size();

        statsLabel = new JLabel(
                String.format(
                        "Total Karakter: %d | Rata-rata Level: %.2f",
                        characterList.size(),
                        avgLevel
                ),
                JLabel.CENTER
        );

        statsLabel.setFont(AppTheme.FONT_BODY);
        statsLabel.setForeground(AppTheme.TEXT_MAIN);
        statsLabel.setBackground(AppTheme.BG_STATUS);
        statsLabel.setOpaque(true);
        statsLabel.setBorder(AppTheme.PANEL_BORDER);

        container.add(statsLabel, BorderLayout.SOUTH);

        add(container, BorderLayout.CENTER);

        getContentPane().setBackground(AppTheme.BG_MAIN);
    }
}
