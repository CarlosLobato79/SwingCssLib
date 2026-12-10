# FlexSwing

![Portada de FlexSwing](docs/assets/flexswing-cover.png)

FlexSwing es una biblioteca Java para construir interfaces de escritorio con Swing mediante propiedades de layout y estilo inspiradas en CSS. Permite distribuir componentes con reglas de Flexbox y configurar aspectos visuales de paneles, como esquinas redondeadas, espacio interior y espacio exterior.

La configuración se realiza desde Java. FlexSwing **no interpreta archivos `.css`** ni sustituye a Swing: agrega una API de layout y componentes que trabajan sobre Swing.

## Estado

El repositorio contiene una biblioteca reutilizable y una aplicación demo independiente. La biblioteca compila para Java 8 o superior. El proyecto aún está en desarrollo; la publicación en Maven Central requiere completar la preparación de la cuenta y el primer release.

## Módulos

| Módulo | Propósito |
| --- | --- |
| `swingcss-library` | Componentes, configuraciones, propiedades y estrategias de layout que consumen las aplicaciones. |
| `swingcss-demo` | Playground visual para probar las propiedades y observar su efecto. No se incluye dentro del JAR de la biblioteca. |

## Funcionalidades

- **Flexbox:** dirección, ajuste de línea, flujo combinado, justificación, alineación de elementos y alineación del contenido.
- **Espacio de caja:** `padding` para el espacio interior del panel y `margin` para el espacio exterior de cada componente hijo.
- **Esquinas y bordes:** radio, color y grosor de borde en los paneles compatibles.
- **Controles con estilo:** botones, etiquetas, campos, selectores, checkbox, radio, toggle, spinner, slider, progreso, listas, tablas y pestañas.
- **Diálogos:** `CssDialog` muestra mensajes y confirmaciones con controles SwingCSS, con opciones de información, advertencia, error y pregunta.
- **Cuadrícula:** `CssGridLayout` distribuye componentes en celdas iguales con columnas y espacios configurables.
- **Scroll y hover:** `CssScrollPane` usa barras redondeadas y `HoverEffect` conecta acciones simples al entrar o salir con el cursor.
- **Java 8:** la API de la biblioteca está dirigida a Java 8 y versiones posteriores.

Estas propiedades son una implementación inspirada en CSS para Swing; no se debe asumir que cada detalle de su comportamiento coincide con un navegador o con la especificación CSS.

## Requisitos

Ejemplo de mensaje y confirmación:

```java
import org.swingcss.ui.dialogs.CssDialog;

CssDialog.showMessageDialog(frame, "Cambios guardados.");

int answer = CssDialog.showConfirmDialog(
        frame,
        "¿Quieres eliminar este elemento?",
        "Confirmar eliminación",
        CssDialog.YES_NO_OPTION);

if (answer == CssDialog.YES_OPTION) {
    // Realizar la eliminación
}
```

`CssDialog` debe llamarse desde el hilo de eventos de Swing, por ejemplo desde el listener de un botón. Sus opciones y códigos de respuesta siguen las convenciones usuales de `JOptionPane`.

- JDK 8 o superior.
- Maven 3.6 o superior.
- Entorno gráfico para ejecutar el playground.

## Compilar el proyecto

Desde la raíz del repositorio:

```bash
mvn clean package
```

El comando compila los módulos y ejecuta las pruebas. Los artefactos se generan en `target/` dentro de cada módulo. El JAR reutilizable queda en:

```text
swingcss-library/target/swingcss-library-1.0-SNAPSHOT.jar
```

Para ejecutar únicamente las pruebas de la biblioteca:

```bash
mvn -pl swingcss-library test
```

## Ejecutar el playground

Desde la raíz:

```bash
mvn install
mvn -f swingcss-demo/pom.xml exec:java
```

El playground permite cambiar `flex-flow`, `flex-direction`, `flex-wrap`, `justify-content`, `align-items`, `align-content`, `border-radius`, `padding` y `margin` para observarlos en una interfaz Swing.

Para ver los controles, la cuadrícula, el scroll y el hover:

```bash
mvn -pl swingcss-demo exec:java -Dexec.args=--components
```

## Inicio rápido

Este ejemplo declara una columna con un encabezado fijo y un cuerpo que ocupa el espacio disponible. Swing vuelve a calcular la distribución al redimensionar la ventana.

```java
import org.swingcss.config.flexbox.FlexConfig;
import org.swingcss.config.flexbox.FlexItem;
import org.swingcss.config.padding.PaddingConfig;
import org.swingcss.properties.flexbox.AlignItems;
import org.swingcss.properties.flexbox.FlexDirection;
import org.swingcss.ui.containers.FlexJPanel;
import org.swingcss.ui.controls.CssLabel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Color;

public class FlexSwingExample {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("FlexSwing example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(720, 420);

            FlexConfig flex = new FlexConfig.Builder()
                    .setFlexDirection(FlexDirection.COLUMN)
                    .setAlignItems(AlignItems.STRETCH)
                    .setGap(12)
                    .build();

            FlexJPanel content = new FlexJPanel(
                    20, Color.DARK_GRAY, 2, flex, null,
                    new PaddingConfig(16, 16));
            content.setBackground(new Color(245, 247, 250));
            content.add(new CssLabel("Encabezado"), FlexItem.fixed(48));
            content.add(new CssLabel("Contenido"), FlexItem.fill());
            frame.setContentPane(content);
            frame.setVisible(true);
        });
    }
}
```

`add(componente)` conserva el tamaño preferido en el eje principal. `FlexItem.fixed` reserva un tamaño, `fill` reparte el espacio restante y `sized` permite declarar base, pesos de crecimiento y reducción, y límites. Con `FlexWrap.WRAP` o `WRAP_REVERSE`, el motor forma líneas según el espacio disponible, reparte el espacio dentro de cada línea y aplica `AlignContent` en el eje transversal. El tamaño preferido para `pack()` se calcula con una sola línea, y el tamaño real del panel determina el ajuste posterior.

El playground Flexbox usa los constructores y tamaños preferidos. Para migrar un panel antiguo, cambia las dimensiones de cada hijo de `setBounds` a su tamaño preferido o a una regla `FlexItem`, agrega el panel a un contenedor que le asigne espacio y retira la llamada a `setConfig(JFrame)`. Ese método sigue disponible para los ejemplos históricos que dependen del motor anterior.

### Cuadrícula, scrollbars y hover

`CssGridLayout` reparte los hijos visibles en columnas de igual tamaño. Para un catálogo adaptable, `CssGridPanel` reduce la cantidad de columnas según el ancho disponible y calcula la altura que necesita el scroll:

```java
import org.swingcss.ui.containers.CssGridPanel;
import org.swingcss.ui.controls.CssScrollPane;
import org.swingcss.ui.effects.HoverEffect;

CssGridPanel catalog = new CssGridPanel(4, 146, 12, 12);
catalog.add(productCard1);
catalog.add(productCard2);

CssScrollPane scroll = CssScrollPane.vertical(catalog);
scroll.setScrollBarColors(new Color(0, 0, 0, 0), new Color(145, 153, 160), new Color(0, 165, 104));

HoverEffect.onHover(productCard1,
        () -> productCard1.setBackground(new Color(235, 247, 242)),
        () -> productCard1.setBackground(Color.WHITE));
```

Las acciones de `HoverEffect` se ejecutan en el Event Dispatch Thread. El listener que devuelve `onHover` se puede quitar después con `removeMouseListener`.

### Configuraciones de espacio

```java
PaddingConfig symmetricPadding = new PaddingConfig(12, 20);
PaddingConfig sidePadding = new PaddingConfig(12, 20, 24, 8);

MarginConfig uniformMargin = new MarginConfig(8);
MarginConfig sideMargin = new MarginConfig(8, 12, 8, 12);
```

- `PaddingConfig(vertical, horizontal)` asigna el primer valor arriba/abajo y el segundo izquierda/derecha. El constructor de cuatro argumentos recibe `top, left, right, bottom`.
- `MarginConfig(top, right, bottom, left)` sigue el orden CSS. El constructor de un argumento aplica el mismo valor a los cuatro lados.
- Los valores se expresan en píxeles.

Al definir una propiedad a la vez que `flex-flow`, `flex-direction` y `flex-wrap` explícitos tienen prioridad sobre los valores equivalentes del preset `flex-flow`.

## Propiedades Flexbox

Las opciones disponibles se representan con enums en `org.swingcss.properties.flexbox`:

| Propiedad | Enum | Valores |
| --- | --- | --- |
| Dirección | `FlexDirection` | `ROW`, `ROW_REVERSE`, `COLUMN`, `COLUMN_REVERSE` |
| Ajuste de línea | `FlexWrap` | `NOWRAP`, `WRAP`, `WRAP_REVERSE` |
| Flujo combinado | `FlexFlow` | Combinaciones de dirección y ajuste, por ejemplo `ROW_WRAP` o `COLUMN_REVERSE_NOWRAP` |
| Justificación principal | `JustifyContent` | `FLEX_START`, `CENTER`, `FLEX_END`, `SPACE_BETWEEN`, `SPACE_AROUND`, `SPACE_EVENLY` |
| Alineación de elementos | `AlignItems` | `FLEX_START`, `FLEX_END`, `CENTER`, `STRETCH`, `BASELINE` |
| Alineación de líneas | `AlignContent` | `START`, `CENTER`, `END`, `STRETCH`, `BETWEEN`, `AROUND` |

## Javadocs

Genera el sitio HTML de referencia de la biblioteca con:

```bash
mvn -pl swingcss-library javadoc:javadoc
```

La salida queda en `swingcss-library/target/javadoc/apidocs/index.html`. Durante el empaquetado también se adjunta el JAR de Javadocs.

## Integración continua

GitHub Actions ejecuta las pruebas de `swingcss-library` en los PR de `dev` hacia `main`, usando Java 8. Para aceptar ese control como requisito de merge, activa la protección de `main` en GitHub y marca como obligatoria la verificación **Java 8 tests**.

Las pruebas se ejecutan localmente desde la raíz con:

```bash
mvn test
```

## Releases de GitHub

Cambios preparados para la próxima versión:

- Layout automático en `FlexJPanel`, con ajuste de líneas y reglas de tamaño por hijo mediante `FlexItem`.
- Cuadrículas adaptables con `CssGridPanel` y desplazamiento vertical mediante `CssScrollPane.vertical`.
- Renderizador de `CssComboBox` compatible con Java 8 y Java 21.
- El playground de Flexbox usa la API declarativa. Los ejemplos históricos aún pueden usar `setConfig(JFrame)`.

El tag es la fuente única de la versión. Al subir un tag con formato `vMAJOR.MINOR.PATCH` —por ejemplo, `v0.0.0`— cuyo commit ya esté contenido en `main`, el workflow usa `0.0.0` como versión Maven y crea el GitHub Release `v0.0.0` con los artefactos `swingcss-library-0.0.0*.jar`:

1. verifica el formato del tag y que pertenezca a `main`;
2. establece la versión Maven a partir del tag;
3. ejecuta las pruebas y empaqueta la biblioteca;
4. crea un GitHub Release con el JAR principal, el JAR de fuentes y el JAR de Javadocs.

Después de integrar el código aprobado a `main`, se crea y se sube el tag así:

```bash
git checkout main
git pull --ff-only
git tag v0.0.0
git push origin v0.0.0
```

El siguiente release usa otro tag, por ejemplo `v0.0.1` para una corrección o `v0.1.0` para una funcionalidad compatible. El workflow rechaza tags que no sigan el formato o cuyo commit no esté en `main`. Publica los artefactos en GitHub Releases; no los publica en Maven Central.

## Landing page

La landing pública del proyecto está en `site/` y se despliega a GitHub Pages cuando hay cambios en esa carpeta sobre `main`. Para habilitar el primer despliegue, abre **Settings → Pages** en el repositorio y selecciona **GitHub Actions** como origen. Luego integra estos archivos en `main` o inicia manualmente el workflow **Deploy project landing page** desde la pestaña Actions.

Al publicarse, la URL del sitio de proyecto será `https://carloslobato79.github.io/SwingCssLib/`. GitHub Pages debe estar habilitado y el repositorio debe ser público para que la landing sea públicamente accesible.

## Publicación en Maven Central

El módulo `swingcss-library` incluye configuración para generar fuentes y Javadocs, firmar artefactos con GPG y enviar un bundle al Central Publisher Portal. El perfil `release` deja el deployment pendiente de validación y publicación manual.

Antes de publicar:

1. confirma que Sonatype Central autoriza el namespace `io.github.carloslobato79`;
2. configura un token de usuario en `~/.m2/settings.xml`, asociado al servidor Maven `central`;
3. instala y configura una clave GPG disponible para Maven en el entorno de publicación;
4. revisa que la versión no termine en `-SNAPSHOT` y que los cambios estén etiquetados en Git.

Con las credenciales configuradas y una versión de release en los POM, prepara y envía el bundle con:

```bash
mvn -Prelease clean deploy
```

Luego revisa el estado del deployment en Central Portal y publícalo desde allí. No se guardan tokens ni claves privadas en este repositorio.

## Licencia

Este proyecto se distribuye bajo la licencia MIT. Consulta el archivo [LICENSE](LICENSE).

## Repositorio

[github.com/CarlosLobato79/SwingCssLib](https://github.com/CarlosLobato79/SwingCssLib)
