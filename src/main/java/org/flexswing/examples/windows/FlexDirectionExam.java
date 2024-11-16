package org.flexswing.examples.windows;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.AlignItems;
import org.flexswing.enums.container.FlexDirection;
import org.flexswing.flexbox.FlexJPanel;
import org.flexswing.flexbox.components.BordererButton;
import org.flexswing.flexbox.components.BordererLabel;
import org.flexswing.layout.boxconfig.PaddingConfig;

import javax.swing.*;
import java.awt.*;

public class FlexDirectionExam extends JFrame {

    private static final int FRAME_WIDTH = 1024;
    private static final int FRAME_HEIGHT = 900;
    private static final int PANEL_COUNT = 4;
    private static final int CARD_COUNT = 3;
    private static final Dimension CARD_SIZE = new Dimension(200, 200);


    public FlexDirectionExam() {
        try {
            this.setTitle("Flexbox Direction Example");
            this.setSize(FRAME_WIDTH, FRAME_HEIGHT);
            this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            this.setLayout(new GridLayout(2, 2));

            FlexJPanel[] panels = createPanels(this);
            addPanelsToFrame(this, panels);


            for (int i = 0; i < panels.length; i++) {
                panels[i].setConfig(this);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }


    private FlexJPanel[] createPanels(JFrame parentComponent) throws Exception {
        FlexJPanel[] panels = new FlexJPanel[PANEL_COUNT];
        FlexDirection[] directions = {
                FlexDirection.ROW,
                FlexDirection.ROW_REVERSE,
                FlexDirection.COLUMN,
                FlexDirection.COLUMN_REVERSE
        };

        for (int i = 0; i < PANEL_COUNT; i++) {
            FlexConfig flexConfig = new FlexConfig.Builder()
                    .setFlexDirection(directions[i])
                    .build();

            panels[i] = new FlexJPanel(15, Color.WHITE, 1, flexConfig, parentComponent, new PaddingConfig(10, 10));
            panels[i].setBackground(new Color(11, 8, 20));
            for (int j = 0; j < CARD_COUNT; j++) {
                panels[i].add(createCard("Title " + (j + 1), "Description for card " + (j + 1), "/images/FlexSwingLib.png", parentComponent));
            }
        }
        return panels;
    }

    private void addPanelsToFrame(JFrame frame, FlexJPanel[] panels) {
        for (FlexJPanel panel : panels) {
            frame.add(panel);
        }
    }


    private FlexJPanel createCard(String title, String description, String imagePath, JFrame jframeParent) {
        FlexConfig config = new FlexConfig.Builder().setFlexDirection(FlexDirection.COLUMN).setAlignItems(AlignItems.CENTER).build();

        FlexJPanel card = new FlexJPanel(10, Color.WHITE, 1, config, jframeParent);
        card.setBackground(new Color(11, 8, 20));
        card.setBorder(BorderFactory.createLineBorder(new Color(11, 8, 20), 1));
        card.setBounds(0, 0, CARD_SIZE.width, CARD_SIZE.height);
        card.setPreferredSize(CARD_SIZE);
        JLabel imageLabel = new JLabel();
        ImageIcon imageIcon = new ImageIcon(this.getClass().getResource(imagePath));
        Image img = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));
        imageLabel.setBounds(0, 0, 100, 100);
        card.add(imageLabel);


        BordererLabel titleLabel = new BordererLabel(title);
        titleLabel.setFont(new Font("New Amsterdam Regular", Font.BOLD, 18));
//        titleLabel.setBounds(0,0,150,20);
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel);

        BordererLabel descriptionLabel = new BordererLabel(description);
        descriptionLabel.setFont(new Font("New Amsterdam Regular", Font.PLAIN, 16));
//        descriptionLabel.setBounds(0,0,150,18);
        descriptionLabel.setForeground(Color.WHITE);
        card.add(descriptionLabel);

        BordererButton moreButton = new BordererButton("Ver más", 10, Color.WHITE, 2, new Color(11, 8, 20), Color.WHITE, Color.WHITE, new Color(11, 8, 20));
//        moreButton.setFont(new Font("New Amsterdam Regular", Font.BOLD, 23));
//        moreButton.setBackground(DEEP_BLUE_BLACK);
//        moreButton.setForeground(OFF_WHITE);
//        moreButton.setBounds(0,0,150,20);
        moreButton.addActionListener(e -> JOptionPane.showMessageDialog(card, "Más información sobre " + title));
        card.add(moreButton);
        card.setConfig(jframeParent);
        return card;
    }
}
