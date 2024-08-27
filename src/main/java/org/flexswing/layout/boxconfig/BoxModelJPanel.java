package org.flexswing.layout.boxconfig;

import javax.swing.*;

public abstract class BoxModelJPanel {
    private JPanel parentPanel;
    int paddingUp;
    int paddingLeft;
    int paddingRight;
    int paddingBottom;

    public BoxModelJPanel() {
        parentPanel = new JPanel();

    }

    public BoxModelJPanel(int x, int y) {
        this.paddingUp = x;
        this.paddingBottom = x;
        this.paddingLeft = y;
        this.paddingRight = x;
    }
    public BoxModelJPanel(int paddingUp, int paddingLeft, int paddingRight, int paddingBottom) {
        this.paddingUp = paddingUp;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight;
        this.paddingBottom = paddingBottom;
    }

    public int getPaddingUp() {
        return paddingUp;
    }

    public void setPaddingUp(int paddingUp) {
        this.paddingUp = paddingUp;
    }

    public int getPaddingLeft() {
        return paddingLeft;
    }

    public void setPaddingLeft(int paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    public int getPaddingRight() {
        return paddingRight;
    }

    public void setPaddingRight(int paddingRight) {
        this.paddingRight = paddingRight;
    }

    public int getPaddingBottom() {
        return paddingBottom;
    }

    public void setPaddingBottom(int paddingBottom) {
        this.paddingBottom = paddingBottom;
    }

    @Override
    public String toString() {
        return "BoxModelJPanel{" +
                "up=" + paddingUp +
                ", left=" + paddingLeft +
                ", right=" + paddingRight +
                ", bottom=" + paddingBottom +
                '}';
    }
}
