package InterfacesHNSC;

import javax.swing.*;
import java.awt.*;

public class TelaConfig extends JFrame {

        public TelaConfig() {

            setTitle("HNSC - CONFIGURAÇÕES");
            setSize(400, 600);
            setBackground(new Color(135, 206, 235));
            setLocationRelativeTo(null);
            setResizable(false);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            JPanel painelConfig = new JPanel();
            painelConfig.setSize(200, 300);
            painelConfig.setLayout(new GridBagLayout());
            painelConfig.setBackground(Color.white);

            add(painelConfig, BorderLayout.CENTER);
            setVisible(true);

        }
    public static void main (String[]args){
        SwingUtilities.invokeLater(() -> {
            new TelaConfig().setVisible(true);
        });
    }
}
