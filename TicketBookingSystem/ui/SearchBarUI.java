package ui;

import javax.swing.*;
import java.awt.*;

public class SearchBarUI {

    public static JTextField create() {
        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(200, 30));
        search.setBackground(Color.DARK_GRAY);
        search.setForeground(Color.WHITE);
        return search;
    }
}