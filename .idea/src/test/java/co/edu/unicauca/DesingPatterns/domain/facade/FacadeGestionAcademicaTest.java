/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.facade;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author vivia
 */
public class FacadeGestionAcademicaTest {
    @Test
    public void testGestionarProyectoCompleto() {
        FacadeGestionAcademica fachada = new FacadeGestionAcademica();
        
        // Ejecutar el método
        fachada.gestionarProyectoCompleto();

        // Si el método no lanza excepción, la prueba pasa
        assertTrue(true);
    }
}
