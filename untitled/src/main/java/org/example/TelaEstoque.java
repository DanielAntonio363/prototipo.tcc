package org.example;

import javax.swing.*;
import java.awt.*;

public class TelaEstoque extends JFrame {
    public TelaEstoque(){

        setTitle("Controle de Estoque");
        setSize(600,400);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(7,2,10,10));

        JLabel lblProduto = new JLabel("Produto:");
        JTextField txtProduto = new JTextField();

        JLabel lblQuantidade = new JLabel("Quantidade:");
        JTextField txtQuantidade = new JTextField();

        JLabel lblValidade = new JLabel("Validade:");
        JTextField txtValidade = new JTextField();

        JLabel lblLote = new JLabel("Lote:");
        JTextField txtLote = new JTextField();

        JButton salvar = new JButton("Salvar");

        painel.add(lblProduto);
        painel.add(txtProduto);

        painel.add(lblQuantidade);
        painel.add(txtQuantidade);

        painel.add(lblValidade);
        painel.add(txtValidade);

        painel.add(lblLote);
        painel.add(txtLote);

        painel.add(new JLabel());
        painel.add(salvar);

        add(painel);

        salvar.addActionListener(e -> {

            String produto = txtProduto.getText();
            String quantidade = txtQuantidade.getText();
            String validade = txtValidade.getText();
            String lote = txtLote.getText();

            JOptionPane.showMessageDialog(null,
                    "Produto: " + produto +
                            "\nQuantidade: " + quantidade +
                            "\nValidade: " + validade +
                            "\nLote: " + lote);

        });

        setVisible(true);
    }

}

