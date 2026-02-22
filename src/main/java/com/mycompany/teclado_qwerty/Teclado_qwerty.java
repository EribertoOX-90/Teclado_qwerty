/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.teclado_qwerty;

/**
 *
 * @author C.F.E.
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Teclado_qwerty extends JFrame {

    private JTextField textBox;

    public Teclado_qwerty() {
        setTitle("Teclado qwerty");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        textBox = new JTextField();
        textBox.setEditable(false);
        textBox.setFont(new Font("Arial", Font.BOLD, 18));
        add(textBox, BorderLayout.NORTH);

        
        JPanel panelTeclado = new JPanel();
        panelTeclado.setLayout(new GridLayout(5, 1)); 

        
        String fila1 = "1234567890";
        String fila2 = "QWERTYUIOP";
        String fila3 = "ASDFGHJKL";
        String fila4 = "ZXCVBNM";

        
        panelTeclado.add(crearFila(fila1));
        panelTeclado.add(crearFila(fila2));
        panelTeclado.add(crearFila(fila3));
        panelTeclado.add(crearFila(fila4));

       
        JPanel filaEspecial = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton espacio = new JButton("");
        espacio.setFont(new Font("Arial", Font.BOLD, 16));
        
        espacio.setPreferredSize(new Dimension(200, 40));
        espacio.addActionListener(e -> textBox.setText(textBox.getText() + " "));
        filaEspecial.add(espacio);

        JButton borrar = new JButton("<-------");
        borrar.setFont(new Font("Arial", Font.BOLD, 16));
        
        borrar.setPreferredSize(new Dimension(120, 40));
        borrar.addActionListener(e -> {
            String texto = textBox.getText();
            if (!texto.isEmpty()) {
                textBox.setText(texto.substring(0, texto.length() - 1));
            }
        });
        filaEspecial.add(borrar);

        panelTeclado.add(filaEspecial);

        add(panelTeclado, BorderLayout.CENTER);

        setSize(600, 350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel crearFila(String teclas) {
        JPanel fila = new JPanel();
        fila.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        for (char c : teclas.toCharArray()) {
            JButton boton = new JButton(String.valueOf(c));
            boton.setFont(new Font("Arial", Font.BOLD, 16));
            boton.setPreferredSize(new Dimension(50, 50));
            boton.addActionListener(e -> textBox.setText(textBox.getText() + boton.getText()));
            fila.add(boton);
        }
        return fila;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Teclado_qwerty());
    }
}