package org.swingcss.demo.examples;

import org.swingcss.demo.Main;
import org.swingcss.style.ComponentStyle;
import org.swingcss.ui.controls.CssButton;
import org.swingcss.ui.controls.BordererLabel;
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.JustifyContent;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.demo.examples.windows.*;
import org.swingcss.ui.containers.FlexJPanel;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.*;


public class FlexSwingLibExamples extends JFrame {

    private final List<OptionMenus> optionMenuList = new ArrayList<>();
    private final int screenWidth;
    private final int screenHeight;

    public FlexSwingLibExamples() {

        optionMenuList.add(new OptionMenus("Flex Direction", "Ver Mas", new FlexDirectionExample()));
        optionMenuList.add(new OptionMenus("Flex Wrap","Ver Mas",new FlexDirectionExample()));

        //Screen info
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.screenWidth = 1000;
        this.screenHeight = screenSize.height - 100;
        //Icon image
        Image iconWindow = new ImageIcon(Main.class.getResource("/images/FlexSwingLib.png")).getImage();
        //Screen loading
//        LoadingFrame loadingFrame = new LoadingFrame(iconWindow);

        //Examples Window Menu
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(screenWidth, screenHeight);
        this.setTitle("Flex Swing Lib Examples");
        this.setLocationRelativeTo(null);
        this.setIconImage(iconWindow);
        this.setLayout(null);


        FlexJPanel header = flexJpanelHeader();
        FlexJPanel body = flexJPanelBody();
        FlexJPanel footer = flexJPanelFooter();

        this.add(header);
        this.add(body);
        this.add(footer);

//        loadingFrame.setVisible(false);
        this.setVisible(true);
    }

    private FlexJPanel flexJpanelHeader() {

        FlexConfig panelFlexConfig = new FlexConfig.Builder().setFlexDirection(FlexDirection.COLUMN).setAlignItems(AlignItems.CENTER).build();


        PaddingConfig paddingConfig = new PaddingConfig(10, 10);
        FlexJPanel panelTexto = new FlexJPanel(panelFlexConfig, this, paddingConfig);
        panelTexto.setBackground(Color.ORANGE);
        panelTexto.setBounds(0, 0, this.getWidth(), 125);

        BordererLabel lblMainTitle = new BordererLabel("Flex Swing Lib", new Font("New Amsterdam Regular", Font.BOLD, 48));
        lblMainTitle.setForeground(Color.BLACK);
        panelTexto.add(lblMainTitle);

        BordererLabel lblSubTitle = new BordererLabel("Java Forever", new Font("New Amsterdam Regular", Font.BOLD, 24));
        lblSubTitle.setForeground(Color.WHITE);
        panelTexto.add(lblSubTitle);
        panelTexto.setConfig(this);

        return panelTexto;
    }

    private FlexJPanel flexJPanelBody() {

        FlexConfig flexConfigPanelEjemplos = new FlexConfig.Builder()
                .setJustifyContent(JustifyContent.SPACE_AROUND)
                .build();

        PaddingConfig paddingConfigEjemplos = new PaddingConfig(10, 10);
        FlexJPanel flexJPanelEjemplos = new FlexJPanel(flexConfigPanelEjemplos, this, paddingConfigEjemplos);
        flexJPanelEjemplos.setBounds(0, 125, this.getWidth(), 530);
        flexJPanelEjemplos.setBackground(Color.BLACK);

        //Config buttons
        FlexConfig flexConfig = new FlexConfig.Builder()
                .setFlexDirection(FlexDirection.COLUMN_REVERSE)
                .setAlignItems(AlignItems.CENTER)
                .build();

        //Botones
        optionMenuList.forEach(optionMenu -> {
            FlexJPanel flexJPanel = new FlexJPanel(10, Color.WHITE, 3, flexConfig, null, new PaddingConfig(10, 10));
            flexJPanel.setBackground(new Color(11, 8, 20));
            flexJPanel.setBounds(0, 0, 150, 100);

            BordererLabel bordererLabel = new BordererLabel(optionMenu.configName, new Font("New Amsterdam Regular", Font.BOLD, 24));
            bordererLabel.setForeground(Color.WHITE);

            ComponentStyle optionButtonStyle = ComponentStyle.builder()
                    .padding(new PaddingConfig(8, 14))
                    .border(Color.WHITE, 1)
                    .borderRadius(10)
                    .background(new Color(11, 8, 20))
                    .foreground(Color.WHITE)
                    .hover(Color.WHITE, Color.BLACK)
                    .build();
            CssButton cssButton = new CssButton(optionMenu.buttomText, optionButtonStyle);
            cssButton.addActionListener(e -> optionMenu.frameExample.setVisible(true));

            flexJPanel.add(cssButton);
            flexJPanel.add(bordererLabel);
            flexJPanel.setConfig(null);
            flexJPanelEjemplos.add(flexJPanel);
        });


        flexJPanelEjemplos.setConfig(this);
        return flexJPanelEjemplos;
    }


    private FlexJPanel flexJPanelFooter() {
        FlexConfig flexConfigPanel = new FlexConfig.Builder().setJustifyContent(JustifyContent.SPACE_AROUND).build();

        FlexJPanel flexJPanel = new FlexJPanel(flexConfigPanel, this, new PaddingConfig(20, 20));
        flexJPanel.setBounds(0, 680, screenWidth, 100);
        flexJPanel.setBackground(Color.ORANGE);

        List<CssButton> cssButtons = new ArrayList<>();

        ComponentStyle footerButtonStyle = ComponentStyle.builder()
                .padding(new PaddingConfig(8, 16))
                .border(Color.RED, 1)
                .borderRadius(10)
                .background(Color.WHITE)
                .foreground(Color.BLACK)
                .hover(Color.RED, Color.WHITE)
                .build();
        cssButtons.add(new CssButton("Github", footerButtonStyle));
        cssButtons.add(new CssButton("Linkedin", footerButtonStyle));
        cssButtons.add(new CssButton("Twitter", footerButtonStyle));

        cssButtons.forEach(flexJPanel::add);
        flexJPanel.setConfig(this);

        return flexJPanel;
    }


    private class OptionMenus {
        String configName = "";
        String buttomText = "";
        JFrame frameExample = null;

        public OptionMenus(String configName, String buttomText, JFrame frameExample) {
            this.configName = configName;
            this.buttomText = buttomText;
            this.frameExample = frameExample;
        }
    }


}
