package InterfacesHNSC;

import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;
import java.awt.*;

public class TelaPainel extends JFrame {

    public TelaPainel(){

        FlatMacLightLaf.setup();
        UIManager.put("Button.arc", 20);      // quanto maior, mais arredondado
        UIManager.put("Component.arc", 20);   // afeta combobox, spinner, etc

        ImageIcon imagem = new ImageIcon("src/imgTelaModulos/ImagemHnsc.png");
        imagem.setImage(imagem.getImage().getScaledInstance(1000,250,Image.SCALE_DEFAULT));

        setTitle("HNSC - PAINEL");
        setSize(1100, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel telaLogo = new JPanel();
        telaLogo.setLayout(new BorderLayout());
        telaLogo.setBackground(Color.WHITE);

        JLabel imagemLogo = new JLabel();
        imagemLogo.setIcon(imagem);
        telaLogo.add(imagemLogo, BorderLayout.NORTH);

        add(telaLogo, BorderLayout.CENTER);

        JPanel painel1 = new JPanel();
        painel1.setBackground(new Color(135,206,235));
        add(painel1, BorderLayout.SOUTH);

        JPanel painelDeLeitos = new JPanel();
        painelDeLeitos.setLayout(new BoxLayout(painelDeLeitos,BoxLayout.X_AXIS));
        painel1.add(painelDeLeitos);
        JLabel leitosVazios = new JLabel("LEITOS VAZIOS:");
        painel1.add(leitosVazios);
        JTextField campoText = new JTextField(2);
        painel1.add(campoText);

        JLabel leitosOcupados = new JLabel("LEITOS OCUPADOS:");
        painel1.add(leitosOcupados);
        JTextField inputLeitosOcupados = new JTextField(2);
        painel1.add(inputLeitosOcupados);

        JLabel leitosEmManutencao = new JLabel("LEITOS EM MANUTENÇÃO:");
        painel1.add(leitosEmManutencao);
        JTextField inputLeitosEmManutencao = new JTextField(2);
        painel1.add(inputLeitosEmManutencao);

    }
    public static void main (String[]args){
        SwingUtilities.invokeLater(() -> {
            new TelaPainel().setVisible(true);
        });
    }
}
