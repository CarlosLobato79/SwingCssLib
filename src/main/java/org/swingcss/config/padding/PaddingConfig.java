package org.swingcss.config.padding;

import lombok.ToString;

/**
 * Representa la configuración de espaciado interno (padding) para un componente.
 * Permite definir márgenes internos en las cuatro direcciones: superior, inferior, izquierda y derecha.
 *
 * <p>Esta clase está diseñada para ser utilizada en conjunto con componentes visuales de la librería SwingCSS.</p>
 */
@ToString
public class PaddingConfig {

    private int paddingUp;
    private int paddingLeft;
    private int paddingRight;
    private int paddingBottom;

    /**
     * Constructor que define el padding vertical (arriba/abajo) y horizontal (izquierda/derecha) de forma simplificada.
     *
     * @param y Padding vertical. Se aplica directamente arriba y multiplicado por 2 abajo.
     * @param x Padding horizontal. Se aplica directamente a la izquierda y multiplicado por 2 a la derecha.
     */
    public PaddingConfig(int y, int x) {
        this.paddingUp = y;
        this.paddingBottom = (y * 2);
        this.paddingLeft = x;
        this.paddingRight = (x * 2);
    }

    /**
     * Constructor completo que permite definir cada valor de padding individualmente.
     * El padding derecho e inferior se duplican automáticamente.
     *
     * @param paddingUp      Padding superior.
     * @param paddingLeft    Padding izquierdo.
     * @param paddingRight   Padding derecho (se multiplicará por 2).
     * @param paddingBottom  Padding inferior (se multiplicará por 2).
     */
    public PaddingConfig(int paddingUp, int paddingLeft, int paddingRight, int paddingBottom) {
        this.paddingUp = paddingUp;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight * 2;
        this.paddingBottom = paddingBottom * 2;
    }

    /**
     * Obtiene el padding superior.
     *
     * @return Valor del padding superior.
     */
    public int getPaddingUp() {
        return paddingUp;
    }

    /**
     * Establece el padding superior.
     *
     * @param paddingUp Nuevo valor para el padding superior.
     */
    public void setPaddingUp(int paddingUp) {
        this.paddingUp = paddingUp;
    }

    /**
     * Obtiene el padding izquierdo.
     *
     * @return Valor del padding izquierdo.
     */
    public int getPaddingLeft() {
        return paddingLeft;
    }

    /**
     * Establece el padding izquierdo.
     *
     * @param paddingLeft Nuevo valor para el padding izquierdo.
     */
    public void setPaddingLeft(int paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    /**
     * Obtiene el padding derecho.
     *
     * @return Valor del padding derecho.
     */
    public int getPaddingRight() {
        return paddingRight;
    }

    /**
     * Establece el padding derecho.
     *
     * @param paddingRight Nuevo valor para el padding derecho.
     */
    public void setPaddingRight(int paddingRight) {
        this.paddingRight = paddingRight;
    }

    /**
     * Obtiene el padding inferior.
     *
     * @return Valor del padding inferior.
     */
    public int getPaddingBottom() {
        return paddingBottom;
    }

    /**
     * Establece el padding inferior.
     *
     * @param paddingBottom Nuevo valor para el padding inferior.
     */
    public void setPaddingBottom(int paddingBottom) {
        this.paddingBottom = paddingBottom;
    }
}
