package componentesp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ComponentesP {
    public static void main(String[] args) {
        // Crear la ventana principal
        JFrame ventana = new JFrame("Contador");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(300, 150);
        ventana.setLayout(new BorderLayout());

        // Etiqueta para mostrar el valor del contador
        JLabel etiquetaContador = new JLabel("0", SwingConstants.CENTER);
        ventana.add(etiquetaContador, BorderLayout.CENTER);

        // Panel para los botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout());

        // Botón para disminuir
        JButton botonMenos = new JButton("-");
        // Botón para reiniciar
        JButton botonReset = new JButton("Reset");
        // Botón para aumentar
        JButton botonMas = new JButton("+");

        // Agregar botones al panel
        panelBotones.add(botonMenos);
        panelBotones.add(botonReset);
        panelBotones.add(botonMas);
        ventana.add(panelBotones, BorderLayout.SOUTH);

        // Variable del contador
        final int[] contador = {0};

        // Acción para aumentar
        botonMas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                contador[0]++;
                etiquetaContador.setText(String.valueOf(contador[0]));
            }
        });

        // Acción para disminuir
        botonMenos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                contador[0]--;
                etiquetaContador.setText(String.valueOf(contador[0]));
            }
        });

        // Acción para reiniciar
        botonReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                contador[0] = 0;
                etiquetaContador.setText("0");
            }
        });

        // Mostrar la ventana
        ventana.setVisible(true);
    }
}

