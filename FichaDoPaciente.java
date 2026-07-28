package InterfacesHNSC.Recepcao;

import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;
import java.awt.*;

public class FichaDoPaciente extends JFrame {

    public FichaDoPaciente() {
        FlatMacLightLaf.setup();

        setTitle("HNS - FICHA DO PACIENTE");
        setSize(1360, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel painel = new JPanel();
        painel.setLayout(new FlowLayout(FlowLayout.CENTER));
        painel.setBorder(BorderFactory.createTitledBorder("Ficha do Paciente"));
        add(painel, BorderLayout.CENTER);

        JLabel linhas = new JLabel("Meu nome é Arthur Henrique Campos, moro em Pará de Minas" +
                "Sou estudante na area de Ti e gostaria de futuramente conseguir arrumar um serviço na area de programacao para que eu possa " +
                "melhor para ter uma familia ou ate mesmo poder ajudar minha mae e meu pai em questao de dividas de casa e ate mesmo viagens");
        linhas.setLayout(new BoxLayout(linhas, BoxLayout.X_AXIS));
        painel.add(linhas);

        JPanel botoes =  new JPanel(new FlowLayout(FlowLayout.CENTER));
        botoes.add(new JButton("Sair"));
        botoes.add(new JButton("Imprimir"));
        add(botoes, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FichaDoPaciente().setVisible(true);
        });

    }
}