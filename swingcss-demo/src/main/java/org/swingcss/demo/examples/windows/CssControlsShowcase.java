package org.swingcss.demo.examples.windows;

import org.swingcss.config.border.BorderConfig;
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.style.ComponentStyle;
import org.swingcss.ui.containers.FlexJPanel;
import org.swingcss.ui.controls.CssButton;
import org.swingcss.ui.controls.CssComboBox;
import org.swingcss.ui.controls.CssPasswordField;
import org.swingcss.ui.controls.CssTextArea;
import org.swingcss.ui.controls.CssTextField;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

/** Visual example of SwingCSS controls and their padding, radius, and states. */
public final class CssControlsShowcase extends JFrame {
    private static final Color CANVAS = new Color(244, 246, 248);
    private static final Color GREEN = new Color(0, 165, 104);

    public CssControlsShowcase() {
        super("SwingCSS | Controles con estilo");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 720);
        setMinimumSize(new Dimension(640, 620));
        setLocationRelativeTo(null);

        FlexJPanel root = panel(new BorderLayout(0, 18));
        root.setBackground(CANVAS);
        root.setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 32));

        JLabel title = new JLabel("Controles SwingCSS");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(38, 45, 52));
        JLabel subtitle = new JLabel("Padding, esquinas redondeadas y estados de interacción");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(105, 114, 122));
        FlexJPanel heading = panel(null);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(title);
        heading.add(Box.createVerticalStrut(6));
        heading.add(subtitle);
        root.add(heading, BorderLayout.NORTH);

        ComponentStyle inputStyle = ComponentStyle.builder()
                .padding(new PaddingConfig(10, 14))
                .border(new BorderConfig(10, new Color(207, 213, 219), 1))
                .background(Color.WHITE)
                .foreground(new Color(42, 49, 55))
                .focusBorderColor(GREEN)
                .build();
        ComponentStyle buttonStyle = ComponentStyle.builder()
                .padding(new PaddingConfig(11, 20))
                .border(new BorderConfig(10, GREEN, 1))
                .background(GREEN)
                .foreground(Color.WHITE)
                .hover(new Color(0, 143, 90), Color.WHITE)
                .pressedBackground(new Color(0, 125, 78))
                .build();

        FlexJPanel samples = panel(new GridLayout(0, 1, 0, 8));
        samples.setBackground(Color.WHITE);
        samples.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        samples.add(fieldLabel("Botón"));
        CssButton button = new CssButton("Pagar venta", buttonStyle);
        button.setAlignmentX(LEFT_ALIGNMENT);
        samples.add(button);
        samples.add(fieldLabel("Campo de texto"));
        CssTextField search = new CssTextField("", inputStyle);
        search.setPlaceholder("Buscar productos");
        samples.add(search);
        samples.add(fieldLabel("Contraseña"));
        CssPasswordField password = new CssPasswordField("", 18, inputStyle);
        password.setPlaceholder("Ingresa tu contraseña");
        samples.add(password);
        samples.add(fieldLabel("Selector"));
        samples.add(new CssComboBox<String>(
                new String[]{"Consumidor Final", "Cliente frecuente"}, inputStyle));
        samples.add(fieldLabel("Área de texto"));
        CssTextArea notes = new CssTextArea("", 4, 30, inputStyle);
        notes.setPlaceholder("Escribe una nota para esta venta...");
        samples.add(notes);
        root.add(samples, BorderLayout.CENTER);

        FlexJPanel footer = panel(new BorderLayout());
        JLabel hint = new JLabel("Haz clic en un campo para ver el borde de foco; pasa el cursor sobre el botón.");
        hint.setForeground(new Color(105, 114, 122));
        hint.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.add(hint, BorderLayout.WEST);
        root.add(footer, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private static JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(new Color(54, 62, 70));
        return label;
    }

    private static FlexJPanel panel(java.awt.LayoutManager layout) {
        FlexJPanel panel = new FlexJPanel(new FlexConfig.Builder().build(), null);
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 0));
        if (layout != null) panel.setLayout(layout);
        return panel;
    }
}
