
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // MENYIAPKAN DATA MODEL
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(
                new Character("Arjuna", CharacterType.WARRIOR, 5)
        );

        manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 8)
        );

        manager.addCharacter(
                new Character("Athena", CharacterType.WARRIOR, 12)
        );

        manager.addCharacter(
                new Character("Legolas", CharacterType.ARCHER, 15)
        );

        manager.addCharacter(
                new Character("Kage", CharacterType.ASSASSIN, 20)
        );

        // MENJALANKAN GUI
        SwingUtilities.invokeLater(() -> {

            MainWindow window = new MainWindow(manager);

            window.setVisible(true);

        });
    }
}
