import javax.swing.SwingUtilities;
import ui.LoginUI;

public class Main {
    public static void main(String[] args) {

        // Run UI on Event Dispatch Thread (Best Practice)
        SwingUtilities.invokeLater(() -> {
            LoginUI.show();
        });
    }
}