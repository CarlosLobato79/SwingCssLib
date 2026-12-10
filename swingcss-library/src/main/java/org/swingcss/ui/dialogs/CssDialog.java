package org.swingcss.ui.dialogs;

import org.swingcss.config.border.BorderConfig;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.style.ComponentStyle;
import org.swingcss.ui.controls.CssButton;
import org.swingcss.ui.controls.CssLabel;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Locale;

/**
 * Styled, reusable message and confirmation dialogs built with SwingCSS controls.
 *
 * <p>The constants and method signatures follow the common {@code JOptionPane}
 * message and confirmation conventions, while the dialog content uses a
 * consistent SwingCSS design. Call these methods on Swing's event dispatch
 * thread, typically from a button or menu action listener.</p>
 *
 * <pre>{@code
 * CssDialog.showMessageDialog(frame, "The sale was saved.");
 * int answer = CssDialog.showConfirmDialog(frame, "Remove this item?",
 *         "Confirm removal", CssDialog.YES_NO_OPTION);
 * }</pre>
 */
public final class CssDialog {
    public static final int ERROR_MESSAGE = 0;
    public static final int INFORMATION_MESSAGE = 1;
    public static final int WARNING_MESSAGE = 2;
    public static final int QUESTION_MESSAGE = 3;
    public static final int PLAIN_MESSAGE = -1;

    public static final int DEFAULT_OPTION = -1;
    public static final int YES_NO_OPTION = 0;
    public static final int YES_NO_CANCEL_OPTION = 1;
    public static final int OK_CANCEL_OPTION = 2;

    public static final int YES_OPTION = 0;
    public static final int NO_OPTION = 1;
    public static final int CANCEL_OPTION = 2;
    public static final int OK_OPTION = 0;
    public static final int CLOSED_OPTION = -1;

    private static final Color INK = new Color(37, 43, 50);
    private static final Color MUTED = new Color(99, 108, 117);
    private static final Color GREEN = new Color(0, 166, 104);
    private static final Color BORDER = new Color(224, 228, 232);

    private CssDialog() { }

    /** Shows an information dialog titled "Information". */
    public static void showMessageDialog(Component parent, Object message) {
        showMessageDialog(parent, message, "Information", INFORMATION_MESSAGE);
    }

    /** Shows a styled message dialog with the default title for its type. */
    public static void showMessageDialog(Component parent, Object message, int messageType) {
        showMessageDialog(parent, message, defaultTitle(messageType), messageType);
    }

    /** Shows a styled message dialog. */
    public static void showMessageDialog(Component parent, Object message, String title, int messageType) {
        DialogView view = new DialogView(parent, message, title, messageType, DEFAULT_OPTION);
        view.open();
    }

    /** Shows a yes/no confirmation dialog and returns one of the option constants. */
    public static int showConfirmDialog(Component parent, Object message, String title, int optionType) {
        if (optionType != YES_NO_OPTION && optionType != YES_NO_CANCEL_OPTION && optionType != OK_CANCEL_OPTION) {
            throw new IllegalArgumentException("Unsupported confirmation option type: " + optionType);
        }
        DialogView view = new DialogView(parent, message, title, QUESTION_MESSAGE, optionType);
        view.open();
        return view.getResult();
    }

    /** Shows a yes/no confirmation dialog titled "Confirmation". */
    public static int showConfirmDialog(Component parent, Object message) {
        return showConfirmDialog(parent, message, "Confirmation", YES_NO_OPTION);
    }

    /** Shows a confirmation dialog with yes/no choices. */
    public static int showConfirmDialog(Component parent, Object message, String title) {
        return showConfirmDialog(parent, message, title, YES_NO_OPTION);
    }

    private static Color accent(int type) {
        switch (type) {
            case ERROR_MESSAGE: return new Color(208, 65, 66);
            case WARNING_MESSAGE: return new Color(218, 143, 27);
            case QUESTION_MESSAGE: return new Color(89, 105, 211);
            case PLAIN_MESSAGE: return new Color(115, 125, 135);
            default: return GREEN;
        }
    }

    private static String defaultTitle(int type) {
        boolean spanish = Locale.getDefault().getLanguage().equals("es");
        switch (type) {
            case ERROR_MESSAGE: return "Error";
            case WARNING_MESSAGE: return spanish ? "Advertencia" : "Warning";
            case QUESTION_MESSAGE: return spanish ? "Confirmación" : "Confirmation";
            default: return spanish ? "Información" : "Information";
        }
    }

    private static String word(String english, String spanish) {
        return Locale.getDefault().getLanguage().equals("es") ? spanish : english;
    }

    private static final class DialogView {
        private final JDialog dialog;
        private final int optionType;
        private int result = CLOSED_OPTION;

        private DialogView(Component parent, Object message, String title, int messageType, int optionType) {
            this.optionType = optionType;
            Window owner = parent == null ? null : SwingUtilities.getWindowAncestor(parent);
            dialog = new JDialog(owner, title == null ? defaultTitle(messageType) : title,
                    Dialog.ModalityType.APPLICATION_MODAL);
            dialog.setUndecorated(true);
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.getRootPane().setBorder(BorderFactory.createLineBorder(BORDER));
            dialog.getRootPane().registerKeyboardAction(event -> close(),
                    javax.swing.KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                    JComponent.WHEN_IN_FOCUSED_WINDOW);

            Color accent = accent(messageType);
            JPanel surface = new JPanel(new BorderLayout(0, 0));
            surface.setBackground(Color.WHITE);

            JPanel topRule = new JPanel();
            topRule.setBackground(accent);
            topRule.setPreferredSize(new Dimension(1, 4));

            JPanel heading = new JPanel(new BorderLayout(12, 0));
            heading.setOpaque(false);
            heading.setBorder(BorderFactory.createEmptyBorder(18, 22, 10, 16));
            CssLabel titleLabel = textLabel(title == null ? defaultTitle(messageType) : title,
                    INK, 16, Font.BOLD);
            heading.add(titleLabel, BorderLayout.CENTER);

            CssButton closeButton = button("×", Color.WHITE, MUTED, false);
            closeButton.setToolTipText(word("Close", "Cerrar"));
            closeButton.setPreferredSize(new Dimension(30, 30));
            closeButton.addActionListener(event -> close());
            heading.add(closeButton, BorderLayout.EAST);
            installDrag(heading);
            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(topRule, BorderLayout.NORTH);
            header.add(heading, BorderLayout.CENTER);
            surface.add(header, BorderLayout.NORTH);

            JPanel body = new JPanel(new BorderLayout(14, 0));
            body.setOpaque(false);
            body.setBorder(BorderFactory.createEmptyBorder(6, 24, 22, 24));
            CssLabel badge = new CssLabel(messageType == ERROR_MESSAGE ? "!" :
                    messageType == WARNING_MESSAGE ? "!" : messageType == QUESTION_MESSAGE ? "?" : "i",
                    ComponentStyle.builder().padding(new PaddingConfig(0, 0))
                            .border(new BorderConfig(22, accent, 0)).background(accent)
                            .foreground(Color.WHITE).build());
            badge.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
            badge.setHorizontalAlignment(SwingConstants.CENTER);
            badge.setPreferredSize(new Dimension(42, 42));
            body.add(badge, BorderLayout.WEST);
            body.add(messageComponent(message), BorderLayout.CENTER);
            surface.add(body, BorderLayout.CENTER);

            JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 0));
            footer.setOpaque(false);
            footer.setBorder(BorderFactory.createEmptyBorder(0, 20, 18, 20));
            addButtons(footer, optionType);
            surface.add(footer, BorderLayout.SOUTH);

            dialog.setContentPane(surface);
            dialog.getRootPane().setDefaultButton(findDefaultButton(footer));
            dialog.pack();
            Dimension size = dialog.getSize();
            dialog.setSize(Math.max(400, size.width), Math.max(164, size.height));
            dialog.setResizable(false);
            dialog.setLocationRelativeTo(parent);
        }

        private void addButtons(JPanel footer, int options) {
            if (options == DEFAULT_OPTION) {
                CssButton ok = button(word("OK", "Aceptar"), GREEN, Color.WHITE, true);
                ok.addActionListener(event -> { result = OK_OPTION; dialog.dispose(); });
                footer.add(ok);
                return;
            }
            if (options == YES_NO_OPTION || options == YES_NO_CANCEL_OPTION) {
                if (options == YES_NO_CANCEL_OPTION) {
                    CssButton cancel = button(word("Cancel", "Cancelar"), Color.WHITE, INK, false);
                    cancel.addActionListener(event -> { result = CANCEL_OPTION; dialog.dispose(); });
                    footer.add(cancel);
                }
                CssButton no = button(word("No", "No"), Color.WHITE, INK, false);
                no.addActionListener(event -> { result = NO_OPTION; dialog.dispose(); });
                footer.add(no);
                CssButton yes = button(word("Yes", "Sí"), GREEN, Color.WHITE, true);
                yes.addActionListener(event -> { result = YES_OPTION; dialog.dispose(); });
                footer.add(yes);
                return;
            }
            CssButton cancel = button(word("Cancel", "Cancelar"), Color.WHITE, INK, false);
            cancel.addActionListener(event -> { result = CANCEL_OPTION; dialog.dispose(); });
            footer.add(cancel);
            CssButton ok = button(word("OK", "Aceptar"), GREEN, Color.WHITE, true);
            ok.addActionListener(event -> { result = OK_OPTION; dialog.dispose(); });
            footer.add(ok);
        }

        private CssButton findDefaultButton(JPanel footer) {
            for (Component component : footer.getComponents()) {
                if (component instanceof CssButton &&
                        (((CssButton) component).getText().equals("OK") ||
                                ((CssButton) component).getText().equals("Aceptar") ||
                                ((CssButton) component).getText().equals("Yes") ||
                                ((CssButton) component).getText().equals("Sí"))) {
                    return (CssButton) component;
                }
            }
            return null;
        }

        private void open() { dialog.setVisible(true); }
        private int getResult() { return result; }
        private void close() { result = CLOSED_OPTION; dialog.dispose(); }

        private static Component messageComponent(Object message) {
            if (message instanceof Component) return (Component) message;
            String value = message == null ? "" : message.toString();
            String escaped = value.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\n", "<br>");
            CssLabel label = textLabel("<html><body style='width: 300px'>" + escaped + "</body></html>",
                    MUTED, 13, Font.PLAIN);
            label.setVerticalAlignment(SwingConstants.CENTER);
            return label;
        }

        private static CssLabel textLabel(String text, Color color, int size, int style) {
            CssLabel label = new CssLabel(text, ComponentStyle.builder()
                    .padding(new PaddingConfig(0, 0))
                    .border(new BorderConfig(0, new Color(0, 0, 0, 0), 0))
                    .background(new Color(0, 0, 0, 0)).foreground(color).build());
            label.setFont(new Font(Font.SANS_SERIF, style, size));
            return label;
        }

        private void installDrag(Component component) {
            MouseAdapter drag = new MouseAdapter() {
                private Point offset;
                @Override public void mousePressed(MouseEvent event) { offset = event.getPoint(); }
                @Override public void mouseDragged(MouseEvent event) {
                    if (offset != null) {
                        Point location = dialog.getLocation();
                        dialog.setLocation(location.x + event.getX() - offset.x,
                                location.y + event.getY() - offset.y);
                    }
                }
            };
            component.addMouseListener(drag);
            component.addMouseMotionListener(drag);
            if (component instanceof JPanel) {
                for (Component child : ((JPanel) component).getComponents()) {
                    if (!(child instanceof CssButton)) installDrag(child);
                }
            }
        }
    }

    private static CssButton button(String text, Color background, Color foreground, boolean primary) {
        ComponentStyle style = ComponentStyle.builder().padding(new PaddingConfig(8, 16))
                .border(new BorderConfig(8, primary ? background : BORDER, 1))
                .background(background).foreground(foreground)
                .hover(primary ? background.darker() : new Color(245, 247, 248), foreground)
                .pressedBackground(primary ? background.darker().darker() : new Color(235, 238, 240))
                .focusBorderColor(primary ? background : new Color(124, 151, 180)).build();
        CssButton button = new CssButton(text, style);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setMinimumSize(new Dimension(76, 36));
        return button;
    }
}
