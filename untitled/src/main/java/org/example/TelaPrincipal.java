package org.example;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal() {

        setTitle("Kantine - Gestão Enxuta");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(7,1,10,10));

        JLabel titulo = new JLabel("KANTINE - GESTÃO ENXUTA DA COZINHA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD,20));

        JButton estoque = new JButton("Controle de Estoque");
        JButton pcp = new JButton("Planejamento (PCP)");
        JButton kanban = new JButton("Kanban (Controle de Produção)");
        JButton ficha = new JButton("Controle de Disperdício");
        JButton POP = new JButton("POP");

        painel.add(titulo);
        painel.add(estoque);
        painel.add(pcp);
        painel.add(kanban);
        painel.add(ficha);
        painel.add(POP);

        add(painel);

        estoque.addActionListener(e -> new TelaEstoque());

        pcp.addActionListener(e -> new TelaPCP());

        kanban.addActionListener(e -> new TelaKanban());

        ficha.addActionListener(e -> new TelaControledeDisperdicio());

        POP.addActionListener(e -> new TelaPOP());

        setVisible(true);
    }
    }
