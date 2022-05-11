package com.javacodejunkie;

import javax.swing.*;
import javax.swing.JFrame;
public class JFrameOne extends JFrame  {
    public JFrameOne(){
        initialize();
    }

    public void initialize(){
        setTitle("JFrameOne");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700,580);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false); // can't change the size
        setVisible(true);
    }
}
