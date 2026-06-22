package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaKanban extends JFrame {
    public TelaKanban() {

        setTitle("Kanban");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());


        JPanel formulario = new JPanel(new GridLayout(3,2,10,10));
        formulario.setBorder(BorderFactory.createTitledBorder("Cadastro de Pedido"));

        JLabel lblPedido = new JLabel("Pedido:");
        JTextField txtPedido = new JTextField();

        JLabel lblResponsavel = new JLabel("Responsável:");
        JTextField txtResponsavel = new JTextField();

        JLabel lblStatus = new JLabel("Status:");

        JComboBox<String> cbStatus = new JComboBox<>();
        cbStatus.addItem("A Fazer");
        cbStatus.addItem("Em Produção");
        cbStatus.addItem("Concluído");

        formulario.add(lblPedido);
        formulario.add(txtPedido);

        formulario.add(lblResponsavel);
        formulario.add(txtResponsavel);

        formulario.add(lblStatus);
        formulario.add(cbStatus);

        painel.add(formulario, BorderLayout.NORTH);


        String[] colunas = {"Pedido","Responsável","Status"};

        DefaultTableModel modelo = new DefaultTableModel(colunas,0);

        JTable tabela = new JTable(modelo);

        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);


        JPanel botoes = new JPanel();

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnFechar = new JButton("Fechar");

        botoes.add(btnAdicionar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        botoes.add(btnFechar);

        painel.add(botoes, BorderLayout.SOUTH);


        btnAdicionar.addActionListener(e -> {

            modelo.addRow(new Object[]{
                    txtPedido.getText(),
                    txtResponsavel.getText(),
                    cbStatus.getSelectedItem()
            });

            txtPedido.setText("");
            txtResponsavel.setText("");
            cbStatus.setSelectedIndex(0);

        });


        btnExcluir.addActionListener(e -> {

            int linha = tabela.getSelectedRow();

            if(linha >= 0){
                modelo.removeRow(linha);
            }

        });



        btnLimpar.addActionListener(e -> {

            txtPedido.setText("");
            txtResponsavel.setText("");
            cbStatus.setSelectedIndex(0);

        });


        btnFechar.addActionListener(e -> dispose());

        add(painel);

        setVisible(true);
    }

}
