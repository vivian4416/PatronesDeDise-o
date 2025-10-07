/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.adapter;

import co.edu.unicauca.DesingPatterns.domain.adapter.Company;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crist
 */
public class CompanyTest {

    public CompanyTest() {
    }

    @Test
    public void testConstructor_InicializaNombreComoCadenaVacia() {
        Company empresa = new Company();
        assertEquals("", empresa.getNombre(),
                "El nombre debe inicializarse como cadena vacía en el constructor");
    }

        @Test
    public void testSetNombre_CambiaCorrectamenteElNombre() {
        Company empresa = new Company();
        String nuevoNombre = "Unicauca";
        empresa.setNombre(nuevoNombre);
        String nombreObtenido = empresa.getNombre();
        assertEquals(nuevoNombre, nombreObtenido, 
            "El nombre obtenido debe coincidir con el nombre establecido");
    }


    @Test
    public void testSetNombre_AceptaNull() {
        Company empresa = new Company();
        empresa.setNombre(null);
        String nombreObtenido = empresa.getNombre();
        assertNull(nombreObtenido, 
            "Debe permitir establecer null como nombre (a menos que se restrinja en el futuro)");
    }

}
