package org.swingcss.ui.effects;

import javax.swing.JComponent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

/** Small helper for running an action when the pointer enters or leaves a component. */
public final class HoverEffect {
    private HoverEffect() { }

    /**
     * Registers enter/exit actions and returns the listener so it can later be removed.
     * Actions run on Swing's event dispatch thread.
     */
    public static MouseAdapter onHover(JComponent component, Runnable onEnter, Runnable onExit) {
        Objects.requireNonNull(component, "component");
        Objects.requireNonNull(onEnter, "onEnter");
        Objects.requireNonNull(onExit, "onExit");
        MouseAdapter listener = new MouseAdapter() {
            private boolean inside;
            @Override public void mouseEntered(MouseEvent event) {
                if (!inside) { inside = true; onEnter.run(); }
            }
            @Override public void mouseExited(MouseEvent event) {
                if (inside) { inside = false; onExit.run(); }
            }
        };
        component.addMouseListener(listener);
        return listener;
    }
}
