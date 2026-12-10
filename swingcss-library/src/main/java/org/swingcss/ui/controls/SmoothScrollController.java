package org.swingcss.ui.controls;

import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import java.awt.Component;
import java.awt.Rectangle;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

/** Smooths discrete wheel input and preserves momentum as new input arrives. */
final class SmoothScrollController implements MouseWheelListener {
    private static final int FRAME_MS = 8;
    private static final double SPRING_FREQUENCY = 24.0;
    private static final double SETTLE_DISTANCE = 0.5;
    private static final double SETTLE_VELOCITY = 8.0;
    private static final double MAX_VELOCITY = 2400.0;
    private static final double HIGH_PRECISION_THRESHOLD = 0.5;

    private final JScrollPane pane;
    private final Timer timer;
    private boolean enabled = true;
    private boolean animating;
    private JScrollBar activeBar;
    private double position;
    private double target;
    private double velocity;
    private long lastFrameNanos;

    SmoothScrollController(JScrollPane pane) {
        this.pane = pane;
        timer = new Timer(FRAME_MS, event -> advance());
        timer.setCoalesce(true);
    }

    void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) stop();
    }

    @Override public void mouseWheelMoved(MouseWheelEvent event) {
        if (!enabled || event.getPreciseWheelRotation() == 0) return;

        int orientation = event.isShiftDown() ? SwingConstants.HORIZONTAL : SwingConstants.VERTICAL;
        JScrollBar bar = orientation == SwingConstants.VERTICAL
                ? pane.getVerticalScrollBar() : pane.getHorizontalScrollBar();
        JViewport viewport = pane.getViewport();
        Component view = viewport.getView();
        int unit = bar.getUnitIncrement();
        if (view instanceof Scrollable) {
            Rectangle visible = viewport.getViewRect();
            int direction = event.getPreciseWheelRotation() > 0 ? 1 : -1;
            unit = ((Scrollable) view).getScrollableUnitIncrement(visible, orientation, direction);
        }

        double distance = event.getPreciseWheelRotation() * event.getScrollAmount() * Math.max(1, unit);
        int current = bar.getValue();

        // Touchpads already deliver frequent, fine-grained deltas. Applying them
        // directly avoids adding latency to input that is smooth by itself.
        if (Math.abs(event.getPreciseWheelRotation()) < HIGH_PRECISION_THRESHOLD) {
            stop();
            bar.setValue(clamp(bar, (int) Math.round(current + distance)));
            event.consume();
            return;
        }

        if (!animating || activeBar != bar) {
            position = current;
            target = current;
            velocity = 0;
        }
        activeBar = bar;
        target = clamp(bar, (int) Math.round(target + distance));
        if (Math.abs(target - position) < SETTLE_DISTANCE) {
            stop();
            event.consume();
            return;
        }

        animating = true;
        lastFrameNanos = System.nanoTime();
        if (!timer.isRunning()) timer.start();
        event.consume();
    }

    private void advance() {
        if (!animating || activeBar == null) {
            timer.stop();
            return;
        }
        long now = System.nanoTime();
        double dt = Math.max(0.001, Math.min(0.04, (now - lastFrameNanos) / 1_000_000_000.0));
        lastFrameNanos = now;

        // Critically damped spring: new wheel events move the target without
        // resetting the current velocity, preventing the stop-start sensation.
        double displacement = target - position;
        double acceleration = SPRING_FREQUENCY * SPRING_FREQUENCY * displacement
                - 2.0 * SPRING_FREQUENCY * velocity;
        velocity = Math.max(-MAX_VELOCITY, Math.min(MAX_VELOCITY, velocity + acceleration * dt));
        position += velocity * dt;

        int bounded = clamp(activeBar, (int) Math.round(position));
        activeBar.setValue(bounded);
        if (bounded == activeBar.getMinimum() && velocity < 0
                || bounded == activeBar.getMaximum() - activeBar.getVisibleAmount() && velocity > 0) {
            position = bounded;
            target = bounded;
            velocity = 0;
        }
        if (Math.abs(target - position) < SETTLE_DISTANCE && Math.abs(velocity) < SETTLE_VELOCITY) {
            position = clamp(activeBar, (int) Math.round(target));
            activeBar.setValue((int) position);
            stop();
        }
    }

    private int clamp(JScrollBar bar, int value) {
        int maximum = Math.max(bar.getMinimum(), bar.getMaximum() - bar.getVisibleAmount());
        return Math.max(bar.getMinimum(), Math.min(value, maximum));
    }

    private void stop() {
        timer.stop();
        animating = false;
        activeBar = null;
        velocity = 0;
    }
}
