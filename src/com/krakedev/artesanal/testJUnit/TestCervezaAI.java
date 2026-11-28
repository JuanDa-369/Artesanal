package com.krakedev.artesanal.testJUnit;

import org.junit.jupiter.api.Test;
import com.krakedev.artesanal.Maquina;
import static org.junit.Assert.assertEquals;

public class TestCervezaAI {


		
    private static final double TOLERANCIA = 0.0001;

    // Valida que se pueda servir cerveza correctamente
    // cuando la máquina tiene suficiente cantidad.
    @Test
    public void testServirCervezaCantidadDisponible() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XL",
                "Cerveza rubia",
                0.05,
                1000
        );

        maquina.recargarCerveza(500);

        double valorPagado = maquina.servirCerveza(200);

        // Debe retornar el valor correspondiente a 200 ml.
        assertEquals(10.0, valorPagado, TOLERANCIA);

        // Debe descontar la cantidad servida.
        assertEquals(300.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que se pueda servir toda la cerveza disponible
    // cuando la cantidad solicitada es exactamente igual
    // a la cantidad actual.
    @Test
    public void testServirTodaLaCervezaDisponible() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XZ",
                "Cerveza negra",
                0.03,
                1000
        );

        maquina.recargarCerveza(300);

        double valorPagado = maquina.servirCerveza(300);

        // El valor a pagar debe ser 300 * 0.03.
        assertEquals(9.0, valorPagado, TOLERANCIA);

        // La máquina debe quedar sin cerveza.
        assertEquals(0.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que la máquina no sirva cerveza
    // cuando la cantidad solicitada supera la disponible.
    @Test
    public void testServirCantidadMayorALaDisponible() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XL",
                "Cerveza roja",
                0.04,
                1000
        );

        maquina.recargarCerveza(200);

        double valorPagado = maquina.servirCerveza(250);

        // Si no puede servir, debe retornar cero.
        assertEquals(0.0, valorPagado, TOLERANCIA);

        // La cantidad actual debe permanecer igual.
        assertEquals(200.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que una máquina vacía no pueda servir cerveza
    // y que su cantidad actual no se modifique.
    @Test
    public void testServirCervezaMaquinaVacia() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XL",
                "Cerveza de temporada",
                0.02
        );

        double valorPagado = maquina.servirCerveza(100);

        // No debe cobrar si no sirve cerveza.
        assertEquals(0.0, valorPagado, TOLERANCIA);

        // La máquina debe continuar vacía.
        assertEquals(0.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que servir cero mililitros no genere cobro
    // ni modifique la cantidad disponible.
    @Test
    public void testServirCeroMililitros() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XL",
                "Cerveza especial",
                0.05,
                1000
        );

        maquina.recargarCerveza(400);

        double valorPagado = maquina.servirCerveza(0);

        // El valor a pagar debe ser cero.
        assertEquals(0.0, valorPagado, TOLERANCIA);

        // La cantidad disponible debe permanecer igual.
        assertEquals(400.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que el segundo constructor establezca
    // correctamente la capacidad máxima predeterminada
    // y que se pueda servir cerveza usando ese constructor.
    @Test
    public void testServirCervezaConSegundoConstructor() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XZ",
                "Cerveza tradicional",
                0.01
        );

        // La capacidad predeterminada debe ser 10000 ml.
        assertEquals(10000.0, maquina.getCapacidadMaxima(), TOLERANCIA);

        maquina.recargarCerveza(500);

        double valorPagado = maquina.servirCerveza(100);

        // Debe cobrar 100 * 0.01.
        assertEquals(1.0, valorPagado, TOLERANCIA);

        // Debe quedar la cantidad restante.
        assertEquals(400.0, maquina.getCantidadActual(), TOLERANCIA);
    }

    // Valida que el primer constructor permita servir
    // una cantidad pequeña y calcular correctamente
    // el valor a pagar.
    @Test
    public void testServirPequenaCantidad() {
        Maquina maquina = new Maquina(
                "Cerveza artesanal",
                "XL",
                "Cerveza ligera",
                0.10,
                1000
        );

        maquina.recargarCerveza(100);

        double valorPagado = maquina.servirCerveza(1);

        // Debe cobrar 1 * 0.10.
        assertEquals(0.10, valorPagado, TOLERANCIA);

        // Debe descontar solamente un mililitro.
        assertEquals(99.0, maquina.getCantidadActual(), TOLERANCIA);
    

    }
}
