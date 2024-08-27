package org.flexswing.examples;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.AlignItemsEnum;
import org.flexswing.enums.container.FlexDirectionEnum;
import org.flexswing.flexbox.FlexJPanel;
import org.flexswing.flexbox.components.BordererButton;
import org.flexswing.flexbox.components.BordererLabel;

import javax.swing.*;
import java.awt.*;

public class FlexDirectionExam {

    private static final int FRAME_WIDTH = 1024;
    private static final int FRAME_HEIGHT = 900;
    private static final int PANEL_COUNT = 4;
    private static final int CARD_COUNT = 3;
    private static final Dimension CARD_SIZE = new Dimension(200, 200);

    // Color 1: Oscuro
    private static final Color DARK_PURPLE = new Color(33, 31, 45);

    // Color 2: Blanco
    private static final Color OFF_WHITE = new Color(253, 253, 254);

    // Color 3: Rosado Oscuro
    private static final Color DUSTY_ROSE = new Color(129, 73, 101);

    // Color 4: Negro Azulado
    private static final Color DEEP_BLUE_BLACK = new Color(8, 7, 18);

    // Color 5: Gris Oscuro
    private static final Color DARK_GRAY_BLUE = new Color(27, 27, 40);

    // Color 6: Rojo Vino
    private static final Color WINE_RED = new Color(148, 31, 74);

    // Color 7: Rojo Vivo
    private static final Color VIBRANT_RED = new Color(239, 42, 82);

    public  FlexDirectionExam() {
        try {
            JFrame frame = new JFrame("Flexbox Example");
            frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(2, 2));

            FlexJPanel[] panels = createPanels(frame);
            addPanelsToFrame(frame, panels);


            for (int i = 0; i < panels.length; i++) {
                panels[i].setConfig(frame);
            }

            frame.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }



    private FlexJPanel[] createPanels(JFrame parentComponent) throws Exception {
        FlexJPanel[] panels = new FlexJPanel[PANEL_COUNT];
        FlexDirectionEnum[] directions = {
                FlexDirectionEnum.ROW,
                FlexDirectionEnum.ROW_REVERSE,
                FlexDirectionEnum.COLUMN,
                FlexDirectionEnum.COLUMN_REVERSE
        };

        for (int i = 0; i < PANEL_COUNT; i++) {
            FlexConfig flexConfig = new FlexConfig();
            flexConfig.setFlexDirection(directions[i]);
            panels[i] = new FlexJPanel(4,OFF_WHITE,1,flexConfig,parentComponent);
            panels[i].setBackground(DEEP_BLUE_BLACK);
            for (int j = 0; j < CARD_COUNT; j++) {
                panels[i].add(createCard("Title " + (j + 1), "Description for card " + (j + 1), "/images/FlexSwingLib.png",parentComponent));
            }
        }
        return panels;
    }

    private void addPanelsToFrame(JFrame frame, FlexJPanel[] panels) {
        for (FlexJPanel panel : panels) {
            frame.add(panel);
        }
    }



    private FlexJPanel createCard(String title, String description, String imagePath,JFrame jframeParent) throws Exception {
        FlexConfig config = new FlexConfig();
        config.setFlexDirection(FlexDirectionEnum.COLUMN);
        config.setAlignItems(AlignItemsEnum.CENTER);
        FlexJPanel card = new FlexJPanel(10,Color.BLACK,1,config,jframeParent);
        card.setBackground(DARK_PURPLE);
        card.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        card.setBounds(0,0,CARD_SIZE.width,CARD_SIZE.height);
        card.setPreferredSize(CARD_SIZE);
        JLabel imageLabel = new JLabel();
        ImageIcon imageIcon = new ImageIcon(this.getClass().getResource(imagePath));
        Image img = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));
        imageLabel.setBounds(0,0,100,100);
        card.add(imageLabel);


        BordererLabel titleLabel = new BordererLabel(title);
        titleLabel.setFont(new Font("New Amsterdam Regular", Font.BOLD, 18));
//        titleLabel.setBounds(0,0,150,20);
        titleLabel.setForeground(OFF_WHITE);
        card.add(titleLabel);

        BordererLabel descriptionLabel = new BordererLabel(description);
        descriptionLabel.setFont(new Font("New Amsterdam Regular", Font.PLAIN, 16));
//        descriptionLabel.setBounds(0,0,150,18);
        descriptionLabel.setForeground(OFF_WHITE);
        card.add(descriptionLabel);

        BordererButton moreButton = new BordererButton("Ver más",15,OFF_WHITE,2,DARK_PURPLE,DEEP_BLUE_BLACK,OFF_WHITE,OFF_WHITE);
        moreButton.setFont(new Font("New Amsterdam Regular", Font.BOLD, 23));
        moreButton.setBackground(DEEP_BLUE_BLACK);
        moreButton.setForeground(OFF_WHITE);
        moreButton.setBounds(0,0,150,20);
        moreButton.addActionListener(e -> JOptionPane.showMessageDialog(card, "Más información sobre " + title));
        card.add(moreButton);
        card.setConfig(jframeParent);
        return card;
    }
}
