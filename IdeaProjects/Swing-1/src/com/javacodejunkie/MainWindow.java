package com.javacodejunkie;

import javax.swing.*;

public class MainWindow {
    private JFrame window;
    public MainWindow() {
        window = new JFrame();
        window.setTitle("Hello World !!!");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(800,500);
        window.setLocationRelativeTo(null); // center
        }
    public void show(){
        window.setVisible(true);
    }
}
