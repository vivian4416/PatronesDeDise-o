/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.adapter;

import co.edu.unicauca.DesingPatterns.domain.adapter.AdaptadorServicioExterno;
import co.edu.unicauca.DesingPatterns.domain.adapter.Company;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crist
 */
public class AdaptadorServicioExternoTest {
    
    public AdaptadorServicioExternoTest() {
    }

    @Test
    public void testGetCompany() {
        System.out.println("obtenerEmpresa");
        AdaptadorServicioExterno instance = new AdaptadorServicioExterno();
        Company expResult = instance.getCompany();
        assertNotNull(expResult, "La empresa no debe ser null");
        assertEquals("Empaques del Cauca", expResult.getNombre(), 
            "El nombre de la empresa debe coincidir con el del servicio externo");
    }
    
}
