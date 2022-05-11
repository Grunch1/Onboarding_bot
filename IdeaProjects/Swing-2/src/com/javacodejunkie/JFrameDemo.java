package com.javacodejunkie;

import javax.swing.*;

public class JFrameDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrameOne frame1 = new JFrameOne();
                JFrameTwo frame2 = new JFrameTwo(); // better // faster // SECURE
                // frame2.___ does not have every JFrame function, but frame1.__ has therefor it is not secure to extend SHIT
            }
        });
    }
}
