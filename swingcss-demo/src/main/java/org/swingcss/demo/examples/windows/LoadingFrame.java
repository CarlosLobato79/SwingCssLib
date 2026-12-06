package org.swingcss.demo.examples.windows;

import org.swingcss.demo.Main;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Objects;

public class LoadingFrame extends JFrame {

    public LoadingFrame(Image iconWindow) {
        this.setTitle("FlexSwingLib");
        this.setSize(900,450);
        this.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setUndecorated(true);
        this.setLocationRelativeTo(this);
        this.setIconImage(iconWindow);
        this.setBackground(Color.BLACK);
//        Background ImageLoad
        JLabel screenLoadBackground = new JLabel();
        screenLoadBackground.setBounds(0,0,this.getWidth(),this.getHeight());
        Image LoadBackground = new ImageIcon(Objects.requireNonNull(Main.class.getResource("/images/FlexLoadBackground.png"))).getImage();
        Icon iconLoad = new ImageIcon(LoadBackground.getScaledInstance(screenLoadBackground.getWidth(), screenLoadBackground.getHeight(), Image.SCALE_SMOOTH));
        screenLoadBackground.setIcon(iconLoad);
        this.add(screenLoadBackground);
        this.setVisible(true);
//      Mensaje de inicio
        JLabel screenTextLoad = new JLabel("");
        screenTextLoad.setFont(new Font("New Amsterdam Regular", Font.BOLD, 22));
        screenTextLoad.setBackground(Color.WHITE);
        screenTextLoad.setForeground(Color.WHITE);
        screenTextLoad.setBounds(50, screenLoadBackground.getHeight() - 90,this.getWidth(),50);
        screenLoadBackground.add(screenTextLoad);
//      Barra de carga
        JProgressBar progressBar = new JProgressBar();
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setBackground(Color.WHITE);
        progressBar.setForeground(Color.ORANGE);
        progressBar.setBorder(new LineBorder(Color.ORANGE));
        progressBar.setBorderPainted(false);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("New Amsterdam Regular", Font.BOLD, 15));

        progressBar.setBounds(50,screenLoadBackground.getHeight() - 50,screenLoadBackground.getWidth()  - 100,20);
        screenLoadBackground.add(progressBar);

        JLabel screenLoadText = new JLabel("V1.0.0");
        screenLoadText.setFont(new Font("New Amsterdam Regular", Font.BOLD, 48));
        screenLoadText.setBackground(Color.WHITE);
        screenLoadText.setForeground(Color.WHITE);
        screenLoadText.setBounds(5,5,600,48);
        screenLoadBackground.add(screenLoadText);

        int counter = 0;
        String[] point = {".","..","..."};
        for (int i = 0; i <= 100; i++) {
            counter++;
            try {
                if(counter >= 3){
                    counter = 0;
                }
                screenTextLoad.setText("Cargando" + point[counter]);
                counter++;
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            progressBar.setValue(i);
        }

    }
}
