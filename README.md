# FlexSwing Library

FlexSwing es una biblioteca de Java que implementa el comportamiento de Flexbox de CSS en aplicaciones Java Swing. Esta librería permite crear diseños flexibles y responsivos en aplicaciones de escritorio usando Swing, imitando el comportamiento y la flexibilidad de los contenedores Flexbox en CSS.

## Contenidos

- [Características](#características)
- [Requisitos](#requisitos)
- [Instalación](#instalación)
- [Uso](#uso)
- [Contribución](#contribución)
- [Licencia](#licencia)

## Características

- **Contenedor Flex**: Implementa el contenedor `FlexContainer` que organiza los componentes hijos en un diseño flexible.
- **Alineación y Justificación**: Soporta propiedades de alineación y justificación similares a Flexbox.
- **Dirección y Wrap**: Permite configurar la dirección del flujo y el ajuste de los elementos.
- **Soporte para Orientaciones**: Soporta orientación horizontal y vertical.

## Requisitos

- **Java 8** o superior.
- **Swing**: La biblioteca requiere la API Swing estándar de Java.

## Instalación

Para instalar la biblioteca, sigue estos pasos:

1. **Descarga**: Clona o descarga el repositorio desde GitHub.

    ```bash
    git clone https://github.com/CarlosLobato79/FlexSwing.git
    ```

2. **Compilación**: Navega al directorio del proyecto y compílalo usando Maven.

    ```bash
    mvn clean install
    ```

3. **Incorporación**: Agrega el archivo JAR generado a tu proyecto Java. Si usas Maven, agrega la dependencia correspondiente al archivo `pom.xml`:

    ```xml
    <dependency>
        <groupId>com.example</groupId>
        <artifactId>flexswing</artifactId>
        <version>1.0.0</version>
    </dependency>
    ```

## Uso

Para usar `FlexContainer`, simplemente crea una instancia de esta clase en tu aplicación Swing y configúralo según tus necesidades. Consulta la documentación de la clase `FlexContainer` para obtener más detalles sobre las propiedades y métodos disponibles.

## Contribución

Si deseas contribuir al proyecto, sigue estos pasos:

1. **Fork** el repositorio y crea una nueva rama para tu característica o corrección.
2. **Desarrolla** tus cambios y escribe pruebas para asegurar que tu código funciona correctamente.
3. **Envía** un Pull Request detallando tus cambios y cómo mejorarían la librería.

## Licencia

Este proyecto está licenciado bajo la Licencia MIT. Consulta el archivo [LICENSE](LICENSE) para obtener detalles completos.
