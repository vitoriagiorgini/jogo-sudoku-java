package br.com.dio.ui.custom.frame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Dimension;

public class MainFrame extends JFrame {

    public MainFrame(final Dimension dimension, final JPanel mainPanel){
        super("Sudoku");
        this.setSize(dimension);
        this.setPreferredSize(dimension);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); //se clicar encerra a operação
        this.setVisible(true);
        this.setLocationRelativeTo(null); //centralizar no meio da tela
        this.setResizable(false);
        this.add(mainPanel);
    }

}