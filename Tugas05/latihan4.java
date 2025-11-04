/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unpas.pp2_c_233040130.modul05;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 *
 * @author ASUS
 */
public class latihan4 {
    
     public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            public void run(){
                JFrame frame = new JFrame ("KANVAS SAYA");
                frame.setSize(400, 300);
                frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
                
                frame.setLayout(new BorderLayout());
                
                JLabel label = new JLabel("LABEL ADA DIATAS(NORTH)");
                JButton button = new JButton("TOMBOL ADA DIBAWAH (SOUTH)");
                JButton west = new JButton("WEST");
                JButton east = new JButton("EAST");
                JButton center = new JButton("CENTER");


              
                
                button.addActionListener((e) -> {
                    label.setText("Tombol di SOUTH Di Klik");
                });
                west.addActionListener((e) -> {
                    label.setText("Tombol di West Di Klik");
                });
                east.addActionListener((e) -> {
                    label.setText("Tombol di East Di Klik");
                });
                center.addActionListener((e) -> {
                    label.setText("Tombol di Center Di Klik");
                });
                
                frame.add(label, BorderLayout.NORTH);
                frame.add(button, BorderLayout.SOUTH);
                frame.add(west, BorderLayout.WEST);
                frame.add(east, BorderLayout.EAST);
                frame.add(center, BorderLayout.CENTER);
                
                button.addActionListener((e) -> {
                    label.setText("Tombol di SOUTH Di Klik");
                });
               
                frame.setVisible(true);
            }
        });  
    
}
     
}
