package org.swingcss.demo.examples.windows;

import org.swingcss.config.border.BorderConfig;
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.layout.grid.CssGridLayout;
import org.swingcss.style.ComponentStyle;
import org.swingcss.ui.containers.FlexJPanel;
import org.swingcss.ui.controls.CssCheckBox;
import org.swingcss.ui.controls.CssLabel;
import org.swingcss.ui.controls.CssList;
import org.swingcss.ui.controls.CssProgressBar;
import org.swingcss.ui.controls.CssRadioButton;
import org.swingcss.ui.controls.CssScrollPane;
import org.swingcss.ui.controls.CssSlider;
import org.swingcss.ui.controls.CssSpinner;
import org.swingcss.ui.controls.CssTabbedPane;
import org.swingcss.ui.controls.CssTable;
import org.swingcss.ui.controls.CssToggleButton;
import org.swingcss.ui.effects.HoverEffect;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/** Visual playground for SwingCSS controls, grid layout, scrollbars, and hover actions. */
public final class SwingCssShowcase extends JFrame {
    private static final Color CANVAS = new Color(244, 246, 248);
    private static final Color GREEN = new Color(0, 165, 104);
    private final ComponentStyle style = ComponentStyle.builder()
            .padding(new PaddingConfig(8, 12))
            .border(new BorderConfig(8, new Color(205, 212, 218), 1))
            .background(Color.WHITE)
            .foreground(new Color(43, 47, 50))
            .focusBorderColor(GREEN)
            .build();

    public SwingCssShowcase() {
        super("SwingCSS | Componentes, grid y scroll");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(860, 680));
        setSize(1100, 820);
        setLocationRelativeTo(null);

        FlexJPanel root = panel(new BorderLayout(0, 16));
        root.setBackground(CANVAS);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        JLabel title = new JLabel("Componentes SwingCSS");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));
        JLabel subtitle = new JLabel("Controles, cuadrícula, scrollbars y acciones hover");
        subtitle.setForeground(new Color(105, 114, 122));
        FlexJPanel heading = panel(new GridLayout(2, 1, 0, 4));
        heading.add(title);
        heading.add(subtitle);
        root.add(heading, BorderLayout.NORTH);

        FlexJPanel grid = panel(new CssGridLayout(2, 14, 14));
        grid.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        grid.add(indicatorsSection());
        grid.add(valuesSection());
        grid.add(collectionsSection());
        grid.add(tabsSection());
        grid.add(hoverSection());
        grid.add(gridExamplesSection());

        CssScrollPane scroll = new CssScrollPane(grid);
        scroll.setScrollBarColors(new Color(0, 0, 0, 0), new Color(145, 153, 160), GREEN);
        root.add(scroll, BorderLayout.CENTER);
        setContentPane(root);
    }

    private FlexJPanel indicatorsSection() {
        FlexJPanel content = panel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        content.add(new CssCheckBox("Recibir notificaciones", style));
        CssRadioButton daily = new CssRadioButton("Diario", style);
        CssRadioButton weekly = new CssRadioButton("Semanal", style);
        ButtonGroup group = new ButtonGroup();
        group.add(daily);
        group.add(weekly);
        content.add(daily);
        content.add(weekly);
        daily.setSelected(true);
        return section("Checkbox y radio", content);
    }

    private FlexJPanel valuesSection() {
        FlexJPanel content = panel(null);
        content.setLayout(new javax.swing.BoxLayout(content, javax.swing.BoxLayout.Y_AXIS));
        CssToggleButton toggle = new CssToggleButton("Modo activo", style);
        toggle.setSelectedColors(GREEN, Color.WHITE);
        toggle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        content.add(toggle);
        content.add(javax.swing.Box.createVerticalStrut(8));
        CssSpinner spinner = new CssSpinner(style);
        spinner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        content.add(spinner);
        content.add(javax.swing.Box.createVerticalStrut(8));
        CssSlider slider = new CssSlider(0, 100, 65);
        slider.setStyle(style);
        slider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        content.add(slider);
        content.add(javax.swing.Box.createVerticalStrut(8));
        CssProgressBar progress = new CssProgressBar();
        progress.setProgressColors(new Color(230, 234, 237), GREEN);
        progress.setValue(68);
        progress.setStringPainted(true);
        progress.setPreferredSize(new Dimension(280, 24));
        progress.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        content.add(progress);
        return section("Toggle, spinner, slider y progreso", content);
    }

    private FlexJPanel collectionsSection() {
        FlexJPanel content = panel(new GridLayout(1, 2, 10, 0));
        CssList<String> list = new CssList<String>(new String[]{
                "Bebidas", "Comidas", "Postres", "Snacks", "Acompañamientos",
                "Desayunos", "Combos", "Otros"
        }, style);
        list.setSelectedIndex(0);
        CssScrollPane listScroll = new CssScrollPane(list);
        listScroll.setPreferredSize(new Dimension(170, 150));
        content.add(listScroll);
        CssTable table = new CssTable(new Object[][]{
                {"Café", "70.00"}, {"Sándwich", "150.00"}, {"Jugo", "80.00"},
                {"Hamburguesa", "180.00"}, {"Ensalada", "125.00"}, {"Brownie", "110.00"},
                {"Té verde", "60.00"}, {"Cheesecake", "120.00"}
        }, new Object[]{"Producto", "Precio"}, style);
        CssScrollPane tableScroll = new CssScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(270, 150));
        content.add(tableScroll);
        return section("Lista y tabla", content);
    }

    private FlexJPanel tabsSection() {
        CssTabbedPane tabs = new CssTabbedPane(style);
        FlexJPanel general = panel(new BorderLayout());
        general.add(new JLabel("Contenido de la pestaña General"), BorderLayout.CENTER);
        FlexJPanel advanced = panel(new BorderLayout());
        advanced.add(new JLabel("Contenido de la pestaña Avanzado"), BorderLayout.CENTER);
        tabs.addTab("General", general);
        tabs.addTab("Avanzado", advanced);
        tabs.setPreferredSize(new Dimension(400, 120));
        return section("Pestañas", tabs);
    }

    private FlexJPanel hoverSection() {
        FlexJPanel content = panel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        CssLabel hoverTarget = new CssLabel("Pasa el cursor por aquí", style);
        HoverEffect.onHover(hoverTarget,
                () -> {
                    hoverTarget.setText("Cursor dentro");
                    hoverTarget.setStyle(style.toBuilder().foreground(GREEN)
                            .background(new Color(232, 247, 240)).build());
                },
                () -> {
                    hoverTarget.setText("Pasa el cursor por aquí");
                    hoverTarget.setStyle(style);
                });
        content.add(hoverTarget);
        return section("HoverEffect: ejecuta acciones simples al entrar y salir", content);
    }

    private FlexJPanel gridExamplesSection() {
        FlexJPanel cells = panel(new CssGridLayout(3, 8, 8));
        Color[] colors = {
                new Color(232, 247, 240), new Color(235, 243, 250), new Color(250, 243, 231),
                new Color(244, 238, 249), new Color(250, 237, 239), new Color(238, 243, 235)
        };
        for (int i = 0; i < colors.length; i++) {
            ComponentStyle cellStyle = style.toBuilder().padding(14, 8)
                    .border(new BorderConfig(8, colors[i].darker(), 1))
                    .background(colors[i]).build();
            cells.add(new CssLabel("Tarjeta " + (i + 1), cellStyle));
        }
        return section("CssGridLayout · 3 columnas", cells);
    }

    private FlexJPanel section(String title, java.awt.Component content) {
        FlexJPanel card = panel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 230, 233)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        JLabel heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 13f));
        card.add(heading, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);
        return card;
    }

    private static FlexJPanel panel(java.awt.LayoutManager layout) {
        FlexJPanel panel = new FlexJPanel(new FlexConfig.Builder().build(), null);
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 0));
        if (layout != null) panel.setLayout(layout);
        return panel;
    }
}
