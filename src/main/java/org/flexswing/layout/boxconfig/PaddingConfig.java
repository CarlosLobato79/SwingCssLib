package org.flexswing.layout.boxconfig;

public class PaddingConfig {

    int paddingUp;
    int paddingLeft;
    int paddingRight;
    int paddingBottom;


    public PaddingConfig(int x, int y) {
        this.paddingUp = x;
        this.paddingBottom = (x * 2);
        this.paddingLeft = y;
        this.paddingRight = (y * 2);
    }

    public PaddingConfig(int paddingUp, int paddingLeft, int paddingRight, int paddingBottom) {
        this.paddingUp = paddingUp;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight * 2;
        this.paddingBottom = paddingBottom * 2;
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
        return "PaddingConfig{" +
                "up=" + paddingUp +
                ", left=" + paddingLeft +
                ", right=" + paddingRight +
                ", bottom=" + paddingBottom +
                '}';
    }
}
