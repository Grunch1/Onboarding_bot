package com;

import javax.swing.*;
import java.awt.*;

public class MainFrame {
    private JFrame frame;

    public MainFrame(){
        initialize();
    }
    private void  initialize(){
        frame = new JFrame();
        frame.setLayout(new BorderLayout(10,5));
        frame.setTitle("Java Swing JPanel Demo"); // Title
        frame.setSize(800,500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(); // cointainer class: has seperate layoutmanager that is seperate from the JFrame that contains it.
        panel.setLayout(new FlowLayout(FlowLayout.CENTER,10,5)); // the layout of our panel // center, leaning, left, right, trailing
        frame.add(panel, BorderLayout.NORTH);
        panel.setBackground(Color.red);
        Button button = new Button("Button");
        panel.add(button);
    }
    public void show(){
        frame.setVisible(true);
    }
}
