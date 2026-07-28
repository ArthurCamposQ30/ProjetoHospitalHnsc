package InterfacesHNSC.Recepcao;

import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;
import java.awt.*;

public class TelaRecepcao extends JFrame {

    public TelaRecepcao() {
        FlatMacLightLaf.setup();
        UIManager.put("Button.arc", 20);
        UIManager.put("Component.arc", 20);

        // Configurações da Janela principal
        setTitle("Cadastro de Internação");
        setSize(750, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a tela
        setLayout(new BorderLayout());

        Font fontPadrao = new Font("SF Pro/Helvetica Neue", Font.PLAIN, 14);

        // Painel Principal que vai empilhar as linhas na vertical
        JPanel painelFormulario = new JPanel();
        painelFormulario.setLayout(new BoxLayout(painelFormulario, BoxLayout.Y_AXIS));
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ----------------------------------------------------
        // LINHA 1: Nome, CPF, RG
        // ----------------------------------------------------
        JPanel linha1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha1.setFont(fontPadrao);
        linha1.add(new JLabel("Nome:"));
        linha1.add(new JTextField(25));

        linha1.add(new JLabel("CPF:"));
        linha1.add(new JTextField(11));

        linha1.add(new JLabel("RG:"));
        linha1.add(new JTextField(10));

        painelFormulario.add(linha1);

        // ----------------------------------------------------
        // LINHA 2: Endereço, Número, Bairro
        // ----------------------------------------------------
        JPanel linha2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha2.setFont(fontPadrao);
        linha2.add(new JLabel("Endereço:"));
        linha2.add(new JTextField(25));

        linha2.add(new JLabel("Nº:"));
        linha2.add(new JTextField(3));

        linha2.add(new JLabel("Bairro:"));
        linha2.add(new JTextField(15));

        painelFormulario.add(linha2);

        // ----------------------------------------------------
        // LINHA 3: Convênio, Bloco, Leito
        // ----------------------------------------------------
        JPanel linha3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha3.setFont(fontPadrao);
        linha3.add(new JLabel("Convênio"));
        linha3.add(new JTextField(18));

        linha3.add(new JLabel("Bloco:"));
        linha3.add(new JTextField(2));

        linha3.add(new JLabel("Leito:"));
        linha3.add(new JTextField(3));

        painelFormulario.add(linha3);

        // Adiciona todo o formulário no centro da janela
        add(painelFormulario, BorderLayout.CENTER);

        // ----------------------------------------------------
        // RODAPÉ: Botões de Ação
        // ----------------------------------------------------
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.setFont(fontPadrao);
        painelBotoes.add(botaoSalvar);
        botaoSalvar.addActionListener(e -> {
            FichaDoPaciente.main(null);});

        JButton botaoCancelar = new JButton("Cancelar");
        botaoCancelar.setFont(fontPadrao);
        botaoCancelar.addActionListener(e -> {
            TelaRecepcao.this.dispose();
        });
        painelBotoes.add(botaoCancelar);


        add(painelBotoes, BorderLayout.SOUTH);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaRecepcao().setVisible(true);
        });
    }
}