package org.swingcss.config.padding;

import lombok.ToString;

/**
 * Configures the internal spacing (CSS padding) between a panel's border and
 * the content area used by Flexbox.
 *
 * <p>All values are pixel counts. The two-argument constructor applies one
 * value to the vertical sides and one to the horizontal sides. The four-value
 * constructor takes arguments in the order top, left, right, bottom.</p>
 */
@ToString
public class PaddingConfig {

    private int paddingUp;
    private int paddingLeft;
    private int paddingRight;
    private int paddingBottom;

    /**
     * Creates symmetric padding for each axis.
     *
     * @param y vertical padding applied to top and bottom
     * @param x horizontal padding applied to left and right
     */
    public PaddingConfig(int y, int x) {
        this.paddingUp = y;
        this.paddingBottom = y;
        this.paddingLeft = x;
        this.paddingRight = x;
    }

    /**
     * Creates padding with an explicit value for each side.
     *
     * @param paddingUp top padding in pixels
     * @param paddingLeft left padding in pixels
     * @param paddingRight right padding in pixels
     * @param paddingBottom bottom padding in pixels
     */
    public PaddingConfig(int paddingUp, int paddingLeft, int paddingRight, int paddingBottom) {
        this.paddingUp = paddingUp;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight;
        this.paddingBottom = paddingBottom;
    }

    /**
     * @return top padding in pixels
     */
    public int getPaddingUp() {
        return paddingUp;
    }

    /**
     * @param paddingUp new top padding in pixels
     */
    public void setPaddingUp(int paddingUp) {
        this.paddingUp = paddingUp;
    }

    /**
     * @return left padding in pixels
     */
    public int getPaddingLeft() {
        return paddingLeft;
    }

    /**
     * @param paddingLeft new left padding in pixels
     */
    public void setPaddingLeft(int paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    /**
     * @return right padding in pixels
     */
    public int getPaddingRight() {
        return paddingRight;
    }

    /**
     * @param paddingRight new right padding in pixels
     */
    public void setPaddingRight(int paddingRight) {
        this.paddingRight = paddingRight;
    }

    /**
     * @return bottom padding in pixels
     */
    public int getPaddingBottom() {
        return paddingBottom;
    }

    /**
     * @param paddingBottom new bottom padding in pixels
     */
    public void setPaddingBottom(int paddingBottom) {
        this.paddingBottom = paddingBottom;
    }
}
