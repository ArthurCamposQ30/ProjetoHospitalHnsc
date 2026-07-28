package InterfacesHNSC;

import InterfacesHNSC.Recepcao.TelaRecepcao;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;
import java.awt.*;

public class TelaDeModulos extends JFrame {

    public TelaDeModulos() {
        FlatMacLightLaf.setup();
        UIManager.put("Button.arc", 20);      // quanto maior, mais arredondado
        UIManager.put("Component.arc", 20);   // afeta combobox, spinner, etc

        ImageIcon iconRecep = new ImageIcon("src/imgTelaModulos/recepcao.png");
        iconRecep.setImage(iconRecep.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconPainel = new ImageIcon("src/imgTelaModulos/painel.png");
        iconPainel.setImage(iconPainel.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconAcessos = new ImageIcon("src/imgTelaModulos/relatorios.png");
        iconAcessos.setImage(iconAcessos.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconRelatorios = new ImageIcon("src/imgTelaModulos/userSair.png");
        iconRelatorios.setImage(iconRelatorios.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconConfig = new ImageIcon("src/imgTelaModulos/config.png");
        iconConfig.setImage(iconConfig.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconeAcompanhante = new ImageIcon("src/imgTelaModulos/iconAcompanhante.png");
        iconeAcompanhante.setImage(iconeAcompanhante.getImage().getScaledInstance(80,50,Image.SCALE_SMOOTH));

        ImageIcon iconLogo = new ImageIcon("src/imgTelaModulos/logoHNSC.png");
        iconLogo.setImage(iconLogo.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));

        setTitle("MÓDULOS HNSC");
        setSize(600,450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setIconImage(iconLogo.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel painelModulos = new JPanel(new GridLayout(3,2,15,15));
        painelModulos.setBackground(UIManager.getColor("Panel.background"));


        JPanel painelLogo = new JPanel(new BorderLayout());

        //AQUI ESTA REFERENCIANDO O TAMANHO DOS MODULOS
        Dimension tamanhobotao = new Dimension(260,240);
        Font fonteBotao = new Font("SF Pro/Helvetica Neue", Font.PLAIN, 14);

        //CRIAÇAO DO BOTAO DO MODULO DE PORTARIA
        JButton recepcao = new JButton("Recepção");
        recepcao.setLayout(new BorderLayout());
        recepcao.setIcon(iconRecep);
        recepcao.setFont(fonteBotao);
        recepcao.setPreferredSize(tamanhobotao);
        recepcao.addActionListener(e -> {
            TelaRecepcao.main(null);
            dispose();
        });

        //CRIAÇAO DO BOTAO DO MODULO DE PAINEL
        JButton Painel = new JButton("Painel");
        Painel.setFont(fonteBotao);
        Painel.setIcon(iconPainel);
        Painel.setPreferredSize(tamanhobotao);
        Painel.addActionListener(e -> {
            TelaPainel.main(null);
            dispose();
        });

        //CRIAÇAO DO BOTAO DO MODULO DE ACESSOS
        JButton relatorios = new JButton("Relatórios");
        relatorios.setIcon(iconAcessos);
        relatorios.setFont(fonteBotao);
        relatorios.setPreferredSize(tamanhobotao);
        relatorios.addActionListener(e -> {
            TelaRelatorios.main(null);
            dispose();
        });

        //CRIAÇAO DO BOTAO DO MODULO DE SAIR
        JButton sair = new JButton("Sair");
        sair.setIcon(iconRelatorios);
        sair.setFont(fonteBotao);
        sair.setPreferredSize(tamanhobotao);
        sair.addActionListener(e -> {
            dispose();
        });

        //CRIAÇAO DO BOTAO DO MODULO DE CONFIGURAÇAO
        JButton config = new JButton("Configurações");
        config.setIcon(iconConfig);
        config.setFont(fonteBotao);
        config.setPreferredSize(tamanhobotao);
        config.addActionListener(e -> {
            TelaConfig.main(null);
            dispose();
        });

        JButton btAcompanhantes = new JButton("Acompanhantes");
        btAcompanhantes.setLayout(new BorderLayout());
        btAcompanhantes.setIcon(iconeAcompanhante);
        btAcompanhantes.setFont(fonteBotao);
        btAcompanhantes.setPreferredSize(tamanhobotao);
        btAcompanhantes.addActionListener(e -> {
                    TelaAcompanhante.main(null);
                    dispose();
                });

        painelModulos.add(recepcao);
        painelModulos.add(Painel);
        painelModulos.add(relatorios);
        painelModulos.add(config);
        painelModulos.add(btAcompanhantes);
        painelModulos.add(sair);

        add(painelModulos,BorderLayout.CENTER);
        add(painelLogo,BorderLayout.SOUTH);

        setVisible(true);

    }
    public static void main (String[]args){
        SwingUtilities.invokeLater(() -> {
            new TelaDeModulos().setVisible(true);
        });
    }
}
