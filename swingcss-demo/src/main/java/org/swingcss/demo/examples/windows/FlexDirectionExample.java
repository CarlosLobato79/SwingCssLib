package org.swingcss.demo.examples.windows;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.style.ComponentStyle;
import org.swingcss.ui.containers.FlexJPanel;
import org.swingcss.ui.controls.CssButton;
import org.swingcss.ui.controls.BordererLabel;
import org.swingcss.config.padding.PaddingConfig;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Objects;

public class FlexDirectionExample extends JFrame {

    private static final int FRAME_WIDTH = 1024;
    private static final int FRAME_HEIGHT = 900;
    private static final int PANEL_COUNT = 4;
    private static final int CARD_COUNT = 3;
    private static final Dimension CARD_SIZE = new Dimension(200, 200);


    public FlexDirectionExample() {
        try {
            this.setTitle("Flexbox Direction Example");
            this.setSize(FRAME_WIDTH, FRAME_HEIGHT);
            this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            this.setLayout(new GridLayout(2, 2));

            FlexJPanel[] panels = createPanels(this);
            addPanelsToFrame(this, panels);


            for (FlexJPanel panel : panels) {
                panel.setConfig(this);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        this.setVisible(true);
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

            panels[i] = new FlexJPanel(100, Color.red, 1, flexConfig, parentComponent, new PaddingConfig(30, 30));
            panels[i].setBackground(new Color(11, 8, 20));
            for (int j = 0; j < CARD_COUNT; j++) {
                panels[i].add(createCard("Title " + (j + 1), "Description for card " + (j + 1), "/images/FlexSwingLib.png", parentComponent));
            }
        }
        return panels;
    }

    private void addPanelsToFrame(JFrame frame, FlexJPanel[] panels) {
        Arrays.stream(panels).forEach(frame::add);
    }



    private FlexJPanel createCard(String title, String description, String imagePath, JFrame jframeParent) {
        FlexConfig config = new FlexConfig.Builder().setFlexDirection(FlexDirection.COLUMN).setAlignItems(AlignItems.CENTER).build();

        FlexJPanel card = new FlexJPanel(10, Color.WHITE, 1, config, jframeParent);
        card.setBackground(new Color(11, 8, 20));
        card.setBorder(BorderFactory.createLineBorder(new Color(11, 8, 20), 1));
        card.setBounds(0, 0, CARD_SIZE.width, CARD_SIZE.height);
        card.setPreferredSize(CARD_SIZE);
        JLabel imageLabel = new JLabel();
        ImageIcon imageIcon = new ImageIcon(Objects.requireNonNull(this.getClass().getResource(imagePath)));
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

        ComponentStyle moreButtonStyle = ComponentStyle.builder()
                .padding(new PaddingConfig(8, 14))
                .border(Color.WHITE, 2)
                .borderRadius(10)
                .background(new Color(11, 8, 20))
                .foreground(Color.WHITE)
                .hover(Color.WHITE, new Color(11, 8, 20))
                .build();
        CssButton moreButton = new CssButton("Ver más", moreButtonStyle);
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
