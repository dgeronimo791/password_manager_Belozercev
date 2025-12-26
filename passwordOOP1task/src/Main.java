import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.nio.file.Path;
import java.util.List;

public class Main {

    private Path storagePath;
    private PasswordManager manager;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Менеджер паролей (Swing)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel statusLabel = new JLabel("Папка для хранения не выбрана");

        JButton chooseFolderBtn = new JButton("Выбрать папку для хранения");
        chooseFolderBtn.addActionListener((ActionEvent e) -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int result = chooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                storagePath = chooser.getSelectedFile().toPath();
                statusLabel.setText("Папка выбрана: " + storagePath.toString());

                try {
                    List<FileStorageNode> nodes = List.of(
                            new FileStorageNode(storagePath.resolve("node1")),
                            new FileStorageNode(storagePath.resolve("node2")),
                            new FileStorageNode(storagePath.resolve("node3"))
                    );
                    manager = new PasswordManager(new CryptoService(), new DistributedStorage(nodes));
                } catch (Exception ex) {
                    statusLabel.setText("Ошибка при создании узлов: " + ex.getMessage());
                }
            }
        });

        JTextField idField = new JTextField();
        idField.setBorder(BorderFactory.createTitledBorder("ID"));

        JPasswordField pwdField = new JPasswordField();
        pwdField.setBorder(BorderFactory.createTitledBorder("Пароль"));

        JButton saveBtn = new JButton("Сохранить пароль");
        saveBtn.addActionListener(e -> {
            if (manager == null) {
                statusLabel.setText("Ошибка: выберите папку для хранения!");
                return;
            }
            String id = idField.getText();
            String pwd = new String(pwdField.getPassword());
            try {
                manager.savePassword(id, pwd);
                statusLabel.setText("Пароль сохранен ✅");
            } catch (Exception ex) {
                statusLabel.setText("Ошибка при сохранении: " + ex.getMessage());
            }
        });

        JButton loadBtn = new JButton("Получить пароль");
        loadBtn.addActionListener(e -> {
            if (manager == null) {
                statusLabel.setText("Ошибка: выберите папку для хранения!");
                return;
            }
            String id = idField.getText();
            try {
                String pwd = manager.loadPassword(id);
                if (pwd == null) statusLabel.setText("Пароль не найден ❌");
                else statusLabel.setText("Пароль: " + pwd);
            } catch (Exception ex) {
                statusLabel.setText("Ошибка при загрузке: " + ex.getMessage());
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        frame.add(chooseFolderBtn, gbc);
        gbc.gridy = 1;
        frame.add(statusLabel, gbc);

        gbc.gridwidth = 2; gbc.gridy = 2;
        frame.add(idField, gbc);
        gbc.gridy = 3;
        frame.add(pwdField, gbc);

        gbc.gridwidth = 1; gbc.gridy = 4; gbc.gridx = 0;
        frame.add(saveBtn, gbc);
        gbc.gridx = 1;
        frame.add(loadBtn, gbc);

        frame.setVisible(true);
    }
}
