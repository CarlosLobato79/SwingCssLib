package org.flexswing;

import org.flexswing.components.FlexComponent;
import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.AlignItemsEnum;
import org.flexswing.enums.container.FlexDirectionEnum;
import org.flexswing.enums.container.JustifyContentEnum;
import org.flexswing.examples.FlexDirectionExam;
import org.flexswing.flexbox.FlexJPanel;
import org.flexswing.flexbox.components.BorderImage;
import org.flexswing.flexbox.components.BordererLabel;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.net.URISyntaxException;

import static org.flexswing.utils.FontTools.loadFontsFromDirectory;


public class Main  {


    public static void main(String[] args) throws URISyntaxException {
        Dimension tamanioPantalla = Toolkit.getDefaultToolkit().getScreenSize();

        loadFontsFromDirectory("/fonts/JetBrainsMono-2.304/fonts/ttf");
        loadFontsFromDirectory("/fonts/New_Amsterdam");

        Image iconWindow = new ImageIcon(Main.class.getResource("/images/FlexSwingLib.png")).getImage();

//      Ventana de carga
        JFrame screenLoad = new JFrame("FlexSwingLib");
        screenLoad.setSize(900,450);
        screenLoad.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        screenLoad.setResizable(false);
        screenLoad.setUndecorated(true);
        screenLoad.setLocationRelativeTo(screenLoad);
        screenLoad.setIconImage(iconWindow);
        screenLoad.setBackground(Color.BLACK);
//        Background ImageLoad
        JLabel screenLoadBackground = new JLabel();
        screenLoadBackground.setBounds(0,0,screenLoad.getWidth(),screenLoad.getHeight());
        Image LoadBackground = new ImageIcon(Main.class.getResource("/images/FlexLoadBackground.png")).getImage();
        Icon iconLoad = new ImageIcon(LoadBackground.getScaledInstance(screenLoadBackground.getWidth(), screenLoadBackground.getHeight(), Image.SCALE_SMOOTH));
        screenLoadBackground.setIcon(iconLoad);
        screenLoad.add(screenLoadBackground);
        screenLoad.setVisible(true);
//      Mensaje de inicio
        JLabel screenTextLoad = new JLabel("");
        screenTextLoad.setFont(new Font("New Amsterdam Regular", Font.BOLD, 22));
        screenTextLoad.setBackground(Color.WHITE);
        screenTextLoad.setForeground(Color.WHITE);
        screenTextLoad.setBounds(50, screenLoadBackground.getHeight() - 90,screenLoad.getWidth(),50);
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

//        Creacion de la ventana principal
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize((int) tamanioPantalla.getWidth(), (int) tamanioPantalla.getHeight());
        frame.setTitle("Flex Swing Lib");
        frame.setLocationRelativeTo(null);

        frame.setIconImage(iconWindow);
        frame.setLayout(null);
//        frame.setResizable(false);
        frame.getContentPane().setBackground(Color.BLACK);

//        Panel con la imagen
        Image Background = new ImageIcon(Main.class.getResource("/images/FlexSwingLib.png")).getImage();
        Icon icon = new ImageIcon(Background.getScaledInstance(200, 200, Image.SCALE_SMOOTH));
        BorderImage panel1 = new BorderImage(icon);
        panel1.setBounds(20,20 ,200,200);

//        Panel con la informacion y botones
        FlexConfig panelFlexConfig = new FlexConfig();
        panelFlexConfig.setFlexDirection(FlexDirectionEnum.COLUMN);
        panelFlexConfig.setAlignItems(AlignItemsEnum.CENTER);
        FlexJPanel panelTexto = new FlexJPanel(panelFlexConfig,frame);
        panelTexto.setBackground(Color.ORANGE);
        panelTexto.setBounds(20,0,frame.getWidth() - 50,100);

        BordererLabel lblMainTitle = new BordererLabel("Flex Swing Lib",new Font("New Amsterdam Regular",Font.BOLD,48));
        lblMainTitle.setForeground(Color.BLACK);
        panelTexto.add(lblMainTitle);

        BordererLabel lblSubTitle = new BordererLabel("Java Forever",new Font("New Amsterdam Regular",Font.BOLD,24));

        lblSubTitle.setForeground(Color.WHITE);
        panelTexto.add(lblSubTitle);

        panelTexto.setConfig(frame);

////        flexConfig.setAlignItems(AlignItemsEnum.CENTER);
//        FlexComponent flexComponent = new FlexComponent(panelTexto,flexConfig,frame);
//        flexComponent.applyFlexboxSettings();
        frame.add(panelTexto);



        screenLoad.setVisible(false);
        frame.setVisible(true);
        FlexDirectionExam exam = new FlexDirectionExam();

    }
}