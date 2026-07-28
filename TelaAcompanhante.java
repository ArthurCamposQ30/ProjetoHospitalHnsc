package InterfacesHNSC;

import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;
import java.awt.*;

public class TelaAcompanhante extends JFrame {
    public TelaAcompanhante() {

        FlatMacLightLaf.setup();

        UIManager.put("Button.arc", 20);
        UIManager.put("Component.arc", 20);

        ImageIcon iconLogo = new ImageIcon(("/Imagens/logoHNSC.png"));;
        iconLogo.setImage(iconLogo.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH));

        setIconImage(iconLogo.getImage());
        setTitle("HNSC - CADASTRO DE ACOMPANHANTES");
        setSize(800,600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Font fontePadrao = new Font("SF Pro/Helvetica Neue ",Font.PLAIN, 12);





        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaAcompanhante().setVisible(true);
        });

    }
}