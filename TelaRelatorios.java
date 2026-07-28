package InterfacesHNSC;

import javax.swing.*;
import java.awt.*;

public class TelaRelatorios {
    public static void main(String[] args) {

        JFrame telaRelatios = new JFrame("HNSC - RELATÓRIOS");
        telaRelatios.setSize(1200,800);
        telaRelatios.setLocationRelativeTo(null);
        telaRelatios.setBackground(new Color(135,206,235));
        telaRelatios.setLayout(null);
        telaRelatios.setResizable(false);
        telaRelatios.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        telaRelatios.setResizable(false);
        telaRelatios.setVisible(true);

        JPanel painel = new JPanel();
        painel.setBackground(Color.WHITE);


        telaRelatios.add(painel);
        telaRelatios.setVisible(true);

    }
}
