package InterfacesHNSC;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    public TelaLogin() {

        ImageIcon ImagemTelaHnsc = new ImageIcon("src/imgTelaModulos/LogoLoginHnsc.png");
        ImagemTelaHnsc.setImage(ImagemTelaHnsc.getImage().getScaledInstance(300, 200, Image.SCALE_DEFAULT));


        //TELA PRINCIPAL DE LOGIN
        setTitle("HNSC - CONTROLE DE ACOMPANHANTES");
        setSize(600, 400);
        setBackground(new Color(135,206,235));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        setIconImage(ImagemTelaHnsc.getImage());

        JPanel painelLogin = new JPanel();
        painelLogin.setLayout(new BoxLayout(painelLogin, BoxLayout.Y_AXIS));
        add(painelLogin, BorderLayout.CENTER);


    }

    public static void main (String[]args){
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}