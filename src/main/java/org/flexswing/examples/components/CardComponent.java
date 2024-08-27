package org.flexswing.examples.components;

import org.flexswing.components.FlexConfig;
import org.flexswing.enums.container.AlignItemsEnum;
import org.flexswing.enums.container.FlexDirectionEnum;
import org.flexswing.flexbox.FlexContainer;
import org.flexswing.flexbox.components.BordererButton;
import org.flexswing.flexbox.components.BordererPanel;

import javax.swing.*;
import java.awt.*;

public class CardComponent extends BordererPanel {

    private String title = "";

    public CardComponent(String title,JFrame parentJFrame){
        super();
        configuracionInicial(title,parentJFrame);

    }

    public CardComponent(int borderRadius, Color borderColor, int borderWidth,String title,JFrame parentJFrame) {
        super(borderRadius, borderColor, borderWidth);
        configuracionInicial(title, parentJFrame);
    }

    public void configuracionInicial(String title, JFrame parentJFrame){

        JLabel titulo = new JLabel(title);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("New Amsterdam Regular", Font.BOLD, 22));
        this.add(titulo);

        BordererButton btnVermas = new BordererButton("Ver mas");
        btnVermas.setCustomBorder(10,Color.BLACK,50);
        btnVermas.setHover(Color.GRAY,Color.BLACK,Color.WHITE,Color.WHITE);
        this.add(btnVermas);

        FlexConfig flexConfig = new FlexConfig();
        flexConfig.setFlexDirection(FlexDirectionEnum.COLUMN);
        flexConfig.setAlignItems(AlignItemsEnum.CENTER);

        FlexContainer flexContainer = new FlexContainer(this, flexConfig,parentJFrame);
    }



}
