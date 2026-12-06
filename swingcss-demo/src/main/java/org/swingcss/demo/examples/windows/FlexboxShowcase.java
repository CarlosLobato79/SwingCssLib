package org.swingcss.demo.examples.windows;

import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.config.margin.MarginConfig;
import org.swingcss.core.BordererJPanel;
import org.swingcss.properties.flexbox.AlignContent;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.properties.flexbox.FlexFlow;
import org.swingcss.properties.flexbox.FlexWrap;
import org.swingcss.properties.flexbox.JustifyContent;
import org.swingcss.ui.containers.FlexJPanel;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SwingUtilities;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/** Interactive visual playground for the Flexbox properties implemented by the library. */
public class FlexboxShowcase extends JFrame {

    private final JComboBox<FlexFlow> flow = new JComboBox<>(FlexFlow.values());
    private final JComboBox<FlexDirection> direction = new JComboBox<>(FlexDirection.values());
    private final JComboBox<FlexWrap> wrap = new JComboBox<>(FlexWrap.values());
    private final JComboBox<JustifyContent> justify = new JComboBox<>(JustifyContent.values());
    private final JComboBox<AlignItems> alignItems = new JComboBox<>(AlignItems.values());
    private final JComboBox<AlignContent> alignContent = new JComboBox<>(AlignContent.values());
    private final JComboBox<String> mode = new JComboBox<>(new String[]{"flex-flow (shorthand)", "direction + wrap"});
    private final JSpinner borderRadius = new JSpinner(new SpinnerNumberModel(24, 0, 100, 2));
    private final JSpinner padding = new JSpinner(new SpinnerNumberModel(18, 0, 60, 2));
    private final JSpinner margin = new JSpinner(new SpinnerNumberModel(8, 0, 40, 2));
    private final JPanel preview = new JPanel(new BorderLayout());

    public FlexboxShowcase() {
        super("FlexSwing · Flexbox visual playground");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setSize(1180, 820);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel heading = new JLabel("Flexbox: cambia una regla y observa las tarjetas", JLabel.LEFT);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
        heading.setBorder(BorderFactory.createEmptyBorder(12, 14, 2, 14));
        JPanel controls = new JPanel(new GridLayout(3, 4, 8, 8));
        controls.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        addControl(controls, "Modo de dirección", mode);
        addControl(controls, "flex-flow", flow);
        addControl(controls, "flex-direction", direction);
        addControl(controls, "flex-wrap", wrap);
        addControl(controls, "justify-content", justify);
        addControl(controls, "align-items", alignItems);
        addControl(controls, "align-content", alignContent);
        addControl(controls, "border-radius (px)", borderRadius);
        addControl(controls, "padding (px)", padding);
        addControl(controls, "margin por tarjeta (px)", margin);

        JPanel top = new JPanel(new BorderLayout());
        top.add(heading, BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        preview.setBorder(BorderFactory.createTitledBorder("Vista previa · 8 componentes de tamaños distintos"));
        add(preview, BorderLayout.CENTER);

        mode.setSelectedIndex(0);
        flow.setSelectedItem(FlexFlow.ROW_WRAP);
        direction.setSelectedItem(FlexDirection.ROW);
        wrap.setSelectedItem(FlexWrap.WRAP);
        justify.setSelectedItem(JustifyContent.SPACE_AROUND);
        alignItems.setSelectedItem(AlignItems.CENTER);
        alignContent.setSelectedItem(AlignContent.BETWEEN);

        addRefreshListener(mode);
        addRefreshListener(flow);
        addRefreshListener(direction);
        addRefreshListener(wrap);
        addRefreshListener(justify);
        addRefreshListener(alignItems);
        addRefreshListener(alignContent);
        addRefreshListener(borderRadius);
        addRefreshListener(padding);
        addRefreshListener(margin);

        SwingUtilities.invokeLater(this::renderPreview);
    }

    private void addControl(JPanel controls, String title, javax.swing.JComponent selector) {
        JPanel field = new JPanel(new BorderLayout(3, 3));
        field.add(new JLabel(title), BorderLayout.NORTH);
        field.add(selector, BorderLayout.CENTER);
        controls.add(field);
    }

    private void addRefreshListener(JComboBox<?> selector) {
        selector.addActionListener(event -> renderPreview());
    }

    private void addRefreshListener(JSpinner selector) {
        selector.addChangeListener((ChangeListener) event -> renderPreview());
    }

    private void renderPreview() {
        FlexConfig.Builder builder = new FlexConfig.Builder()
                .setJustifyContent((JustifyContent) justify.getSelectedItem())
                .setAlignItems((AlignItems) alignItems.getSelectedItem())
                .setAlignContent((AlignContent) alignContent.getSelectedItem());

        if (mode.getSelectedIndex() == 0) {
            builder.setFlow((FlexFlow) flow.getSelectedItem());
        } else {
            builder.setFlexDirection((FlexDirection) direction.getSelectedItem())
                    .setWrap((FlexWrap) wrap.getSelectedItem());
        }

        int paddingValue = (Integer) padding.getValue();
        FlexJPanel flexPanel = new FlexJPanel(
                (Integer) borderRadius.getValue(), new Color(105, 165, 210), 2,
                builder.build(), this,
                new PaddingConfig(paddingValue, paddingValue, paddingValue, paddingValue));
        flexPanel.setBackground(new Color(31, 34, 43));
        for (int i = 0; i < 8; i++) {
            flexPanel.add(createCard(i), new MarginConfig((Integer) margin.getValue()));
        }

        preview.removeAll();
        preview.add(flexPanel, BorderLayout.CENTER);
        preview.revalidate();
        preview.doLayout();
        flexPanel.setConfig(this);
        preview.repaint();
    }

    private JPanel createCard(int index) {
        Color[] colors = {
                new Color(68, 124, 180), new Color(78, 145, 120),
                new Color(183, 119, 65), new Color(135, 96, 165)
        };
        BordererJPanel card = new BordererJPanel((Integer) borderRadius.getValue(), Color.WHITE, 1) {{
            setLayout(new FlowLayout(FlowLayout.CENTER, 4, 8));
        }};
        card.setBackground(colors[index % colors.length]);
        card.setPreferredSize(new Dimension(150 + (index % 3) * 22, 76 + (index % 3) * 18));
        card.setBounds(0, 0, card.getPreferredSize().width, card.getPreferredSize().height);
        JLabel label = new JLabel("Item " + (index + 1));
        label.setForeground(Color.WHITE);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 16f));
        card.add(label);
        return card;
    }
}
