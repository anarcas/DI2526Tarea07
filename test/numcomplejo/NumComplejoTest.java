/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package numcomplejo;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

/**
 * Contiene las pruebas para validar que las operaciones con números complejos funcionan bien.
 * 
 * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 03/05/2026
 */
public class NumComplejoTest {

    private NumComplejo numComplejo;
    private NumComplejo c1;
    private NumComplejo c2;

    /**
     * Prepara los datos y limpia los objetos antes de empezar cada prueba.
     */
    @Before
    public void Before() {

        System.out.println("*-*-*-*-*-*-*");
        System.out.println("   Before");
        System.out.println("*-*-*-*-*-*-*\n");

        // Se inicia el objeto de operaciones antes de cada test
        numComplejo = new NumComplejo();
        // Se definen los números de prueba (3+2i) y (-1+2i)
        c1 = new NumComplejo(3.0, 2.0);
        c2 = new NumComplejo(-1.0, 2.0);
    }

    /**
     * Confirma que el sistema avisa de un error cuando se intenta dividir por cero.
     */
    @Test(expected = ArithmeticException.class)
    public void testDividirIndeterminado() {

        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        System.out.println("Prueba dividir (Indeterminado): public NumComplejo dividirComplejos (NumComplejo c1, NumComplejo c2)");
        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");

        NumComplejo cCero = new NumComplejo(0.0, 0.0);
        numComplejo.dividirComplejos(c1, cCero);
    }

    /**
     * Comprueba que la división entre dos números da el resultado decimal exacto.
     */
    @Test
    public void testDividir() {

        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        System.out.println("Prueba dividir: public NumComplejo dividirComplejos (NumComplejo c1, NumComplejo c2)");
        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");

        NumComplejo resultado = numComplejo.dividirComplejos(c1, c2);
        // 0.2-1.6i
        assertEquals(0.2, resultado.getpReal(), 0.0001);
        assertEquals(-1.6, resultado.getpImaginaria(), 0.0001);
    }

    /**
     * Verifica que la multiplicación de valores se calcula de forma correcta.
     */
    @Test
    public void testMultiplicar() {

        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        System.out.println("Prueba multiplicar: public NumComplejo multiplicarComplejos (NumComplejo c1, NumComplejo c2)");
        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");

        NumComplejo resultado = numComplejo.multiplicarComplejos(c1, c2);
        // -7.0+4.0i
        assertEquals(-7.0, resultado.getpReal(), 0.0001);
        assertEquals(4.0, resultado.getpImaginaria(), 0.0001);
    }

    /**
     * Revisa que la suma de las partes reales e imaginarias sea la adecuada.
     */
    @Test
    public void testSumar() {

        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        System.out.println("Prueba sumar: public NumComplejo sumarComplejos (NumComplejo c1, NumComplejo c2)");
        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");

        NumComplejo resultado = numComplejo.sumarComplejos(c1, c2);
        // (3-1) = 2.0 real | (2+2) = 4.0 imaginaria
        assertEquals(2.0, resultado.getpReal(), 0.0001);
        assertEquals(4.0, resultado.getpImaginaria(), 0.0001);
    }

    /**
     * Valida que al restar los números se obtiene la diferencia esperada.
     */
    @Test
    public void testRestar() {

        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        System.out.println("Prueba restar: public NumComplejo restarComplejos (NumComplejo c1, NumComplejo c2)");
        System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");

        NumComplejo resultado = numComplejo.restarComplejos(c1, c2);
        // (3 - (-1)) = 4.0 real | (2 - 2) = 0.0 imaginaria
        assertEquals(4.0, resultado.getpReal(), 0.0001);
        assertEquals(0.0, resultado.getpImaginaria(), 0.0001);
    }

}
