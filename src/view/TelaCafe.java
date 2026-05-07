package view;

import decorator.Canela;
import decorator.Chocolate;
import decorator.Leite;
import model.Bebida;
import model.CafeSimples;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class TelaCafe extends JFrame {

    private JCheckBox leite;
    private JCheckBox chocolate;
    private JCheckBox canela;
    private JTextArea resultado;


    public TelaCafe() {
        setTitle("Cafeteria - Senai Petrolina");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        leite = new JCheckBox("Leite (+2)");
        leite.setBounds(20, 20, 200, 30);

        chocolate = new JCheckBox("Chocolate (+3)");
        chocolate.setBounds(20, 50, 200, 30);

        canela = new JCheckBox("Canela (+7)");
        canela.setBounds(20, 80, 200, 30);

        JButton btnCalcular = new JButton("Montar Café");
        btnCalcular.setBounds(20, 120, 150, 30);

        resultado = new JTextArea();
        resultado.setBounds(20, 160, 340, 80);

        btnCalcular.addActionListener(this::calcular);

        add(leite);
        add(chocolate);
        add(canela);
        add(btnCalcular);
        add(resultado);
    }
        private void calcular(ActionEvent e){
            Bebida bebida = new CafeSimples();

            if (leite.isSelected()) {
                bebida = new Leite(bebida);
            }
            if (chocolate.isSelected()) {
                bebida = new Chocolate(bebida);
            }
            if (canela.isSelected()) {
                bebida = new Canela(bebida);
            }
            resultado.setText(bebida.getDescricao() + "\nPreço: R$ " + bebida.getPreco());
        }
    }


