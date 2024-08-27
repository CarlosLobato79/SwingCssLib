package org.flexswing.flexbox;

import org.flexswing.components.FlexComponent;
import org.flexswing.components.FlexConfig;
import org.flexswing.interfaces.SetConfigFlex;
import org.flexswing.flexbox.components.BordererPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Este es un panel que ya trae integrado el flex
 */
public class FlexJPanel extends BordererPanel implements SetConfigFlex {

    private FlexComponent flexComponent;
    private FlexConfig  flexConfig = new FlexConfig();

    public FlexJPanel(FlexConfig flexConfig,JFrame parentJframe) {
        super(0,new Color(0,0,0,0),0);
        this.flexConfig = flexConfig;
//        this.flexComponent = new FlexComponent(this, flexConfig, parentJframe);
    }

    public FlexJPanel(int borderRadius, Color borderColor, int borderWidth,FlexConfig flexConfig,JFrame parentJframe) {
        super(borderRadius, borderColor, borderWidth);
        this.flexConfig = flexConfig;
        this.setBounds(this.getX()+ 100,this.getY()+borderWidth ,this.getWidth()-borderWidth,this.getHeight() - borderWidth);
//        this.flexComponent = new FlexComponent(this, flexConfig, parentJframe);
    }


    @Override
    public void setConfig(JFrame parentJframe)  {
        this.flexComponent = new FlexComponent(this, this.flexConfig, parentJframe);
        this.flexComponent.applyFlexboxSettings();
    }


}
