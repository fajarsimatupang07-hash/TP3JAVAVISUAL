
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private JTextField nameField;
    private JComboBox<CharacterType> roleCombo;
    private JSpinner levelSpinner;

    private JLabel messageLabel;
    private JButton addButton;

    private CharacterManager manager;
    private Runnable refreshCallback;

    private Border normalBorder;
    private Border errorBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable refreshCallback) {

        this.manager = manager;
        this.refreshCallback = refreshCallback;

        initComponents();
    }

    private void initComponents() {

        setLayout(new BorderLayout(8, 8));
        setBackground(AppTheme.BG_CARD);

        setBorder(BorderFactory.createCompoundBorder(
                AppTheme.PANEL_BORDER,
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        // JUDUL FORM
        JLabel title = new JLabel("Tambah Karakter Baru");

        title.setFont(AppTheme.FONT_BODY);
        title.setForeground(AppTheme.TEXT_MAIN);

        add(title, BorderLayout.NORTH);

        // PANEL INPUT
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));

        inputPanel.setBackground(AppTheme.BG_CARD);

        // NAMA
        JLabel nameLabel = new JLabel("Nama Karakter");
        nameLabel.setForeground(AppTheme.TEXT_MAIN);

        nameField = new JTextField(15);

        nameField.setFont(AppTheme.FONT_BODY);

        normalBorder = nameField.getBorder();

        errorBorder = BorderFactory.createLineBorder(
                Color.RED, 2
        );

        // ROLE
        JLabel roleLabel = new JLabel("Role");

        roleLabel.setForeground(AppTheme.TEXT_MAIN);

        roleCombo = new JComboBox<>(CharacterType.values());

        // LEVEL
        JLabel levelLabel = new JLabel("Level (1-99)");

        levelLabel.setForeground(AppTheme.TEXT_MAIN);

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);

        inputPanel.add(roleLabel);
        inputPanel.add(roleCombo);

        inputPanel.add(levelLabel);
        inputPanel.add(levelSpinner);

        add(inputPanel, BorderLayout.CENTER);

        // PANEL BAWAH
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        bottomPanel.setBackground(AppTheme.BG_CARD);

        messageLabel = new JLabel(" ");

        messageLabel.setFont(AppTheme.FONT_SMALL);
        messageLabel.setForeground(AppTheme.TEXT_MUTED);

        addButton = new JButton("Tambah Karakter");

        addButton.addActionListener(e -> submitCharacter());

        bottomPanel.add(messageLabel, BorderLayout.CENTER);
        bottomPanel.add(addButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // VALIDASI NAMA
    private String validateName(String name) {

        // 1. KELENGKAPAN
        if (name == null || name.isEmpty()) {
            return "Nama karakter wajib diisi!";
        }

        // 2. PANJANG
        if (name.length() < 2 || name.length() > 20) {
            return "Nama harus terdiri dari 2-20 karakter!";
        }

        // 3. FORMAT
        if (!name.matches("[\\p{L}]+( [\\p{L}]+)*")) {
            return "Nama hanya boleh berisi huruf dan satu spasi antar kata!";
        }

        // 4. KEUNIKAN
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan!";
        }

        return null;
    }

    // PROSES SUBMIT
    private void submitCharacter() {

        nameField.setBorder(normalBorder);

        try {

            // Membersihkan input
            String name = nameField.getText().trim();

            // Membaca spinner setelah commitEdit
            levelSpinner.commitEdit();

            int level = (Integer) levelSpinner.getValue();

            CharacterType role =
                    (CharacterType) roleCombo.getSelectedItem();

            // VALIDASI VIEW
            String error = validateName(name);

            if (error != null) {

                showError(error, nameField);

                return;
            }

            // MEMBUAT OBJECT MODEL
            Character character = new Character(
                    name,
                    role,
                    level
            );

            // MENAMBAHKAN KE MANAGER
            manager.addCharacter(character);

            // BERHASIL
            showSuccess(
                    "Karakter " + name + " berhasil ditambahkan!"
            );

            // RESET FORM
            nameField.setText("");

            roleCombo.setSelectedIndex(0);

            levelSpinner.setValue(1);

            nameField.setBorder(normalBorder);

            // MEMPERBARUI DAFTAR
            refreshCallback.run();

            nameField.requestFocusInWindow();

        } catch (ParseException ex) {

            showError(
                    "Level harus berupa angka yang valid!",
                    levelSpinner
            );

        } catch (IllegalArgumentException ex) {

            showError(
                    ex.getMessage(),
                    nameField
            );
        }
    }

    // PESAN ERROR
    private void showError(String message, JComponent component) {

        messageLabel.setText(message);
        messageLabel.setForeground(Color.RED);

        if (component == nameField) {
            nameField.setBorder(errorBorder);
        }

        component.requestFocusInWindow();
    }

    // PESAN SUKSES
    private void showSuccess(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(
                new Color(46, 204, 113)
        );
    }
}
