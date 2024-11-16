package org.flexswing.layout.strategy;

import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;


class JustifyContentImplTest {

    @Test
    void testSpaceAroundRow_NoOverflow() throws Exception {
        // Crear instancia de la clase que contiene el método privado
        JustifyContentImpl jc = new JustifyContentImpl();

        // Crear un contenedor y componentes simulados
        JPanel container = new JPanel();
        container.setBounds(0, 0, 500, 100); // 500px de ancho

        JButton button1 = new JButton();
        button1.setBounds(0, 0, 100, 50); // 100px de ancho
        JButton button2 = new JButton();
        button2.setBounds(0, 0, 100, 50); // 100px de ancho
        JButton button3 = new JButton();
        button3.setBounds(0, 0, 100, 50); // 100px de ancho

        Component[] components = { button1, button2, button3 };

        // Obtener el método privado mediante reflexión
        Method metodoPrivado = jc.getClass().getDeclaredMethod("spaceAroundRow", Component.class, Component[].class);

        // Hacer el método accesible
        metodoPrivado.setAccessible(true);

        // Invocar el método con los parámetros
        Component[] result = (Component[]) metodoPrivado.invoke(jc, container, (Object) components);

        // Verificar los resultados: asegúrate de que los componentes se hayan colocado correctamente
        assertEquals(100, result[0].getWidth());
        assertEquals(100, result[1].getWidth());
        assertEquals(100, result[2].getWidth());

        // Verifica las posiciones X para asegurarte de que haya espacio alrededor
        assertTrue(result[0].getX() > 0);
        assertTrue(result[1].getX() > result[0].getX());
        assertTrue(result[2].getX() > result[1].getX());
    }

//    @Test
//    void testSpaceAroundRow_WithOverflow() throws Exception {
//        // Crear instancia de la clase que contiene el método privado
//        JustifyContentImpl jc = new JustifyContentImpl();
//
//        // Crear un contenedor y componentes simulados
//        JPanel container = new JPanel();
//        container.setBounds(0, 0, 200, 100); // 200px de ancho
//
//        JButton button1 = new JButton();
//        button1.setBounds(0, 0, 100, 50); // 100px de ancho
//        JButton button2 = new JButton();
//        button2.setBounds(0, 0, 100, 50); // 100px de ancho
//        JButton button3 = new JButton();
//        button3.setBounds(0, 0, 100, 50); // 100px de ancho
//
//        Component[] components = { button1, button2, button3 };
//
//        // Obtener el método privado mediante reflexión
//        Method metodoPrivado = jc.getClass().getDeclaredMethod("spaceAroundRow", Component.class, Component[].class);
//
//        // Hacer el método accesible
//        metodoPrivado.setAccessible(true);
//
//        // Invocar el método con los parámetros
//        Component[] result = (Component[]) metodoPrivado.invoke(jc, container, (Object) components);
//
//        // Verificar los resultados: en caso de overflow, el tamaño de los componentes debe cambiar
//        int overflowItemSize = 200 / 3; // Según el código, debe ser el tamaño promedio del contenedor dividido por el número de componentes
//
//        assertEquals(overflowItemSize, result[0].getWidth());
//        assertEquals(overflowItemSize, result[1].getWidth());
//        assertEquals(overflowItemSize, result[2].getWidth());
//
//        // Verifica las posiciones X para asegurarte de que estén correctamente alineadas
//        assertEquals(overflowItemSize, result[0].getX());
//        assertEquals(overflowItemSize * 2, result[1].getX());
//        assertEquals(overflowItemSize * 3, result[2].getX());
//    }




}