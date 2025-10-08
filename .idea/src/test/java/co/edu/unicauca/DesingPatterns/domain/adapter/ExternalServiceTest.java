/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.adapter;

import co.edu.unicauca.DesingPatterns.domain.adapter.ExternalService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crist
 */
public class ExternalServiceTest {
       @Test
    public void testGetCompanyData_DevuelveJsonConFormatoEsperado() {
        ExternalService servicio = new ExternalService();
        String jsonData = servicio.getCompanyData();

        assertNotNull(jsonData, "El JSON no debe ser null");
        assertFalse(jsonData.isEmpty(), "El JSON no debe estar vacío");
        assertTrue(jsonData.contains("\"name\":\"Empaques del Cauca\""), 
            "El JSON debe contener el nombre de la empresa esperado");
        
        try {
            new org.json.JSONObject(jsonData);
            // Si no lanza excepción, es JSON válido
        } catch (Exception e) {
            fail("El resultado debe ser un JSON válido");
        }
    }
}
