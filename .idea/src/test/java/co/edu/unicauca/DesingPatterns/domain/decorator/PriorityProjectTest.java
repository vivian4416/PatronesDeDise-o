
package co.edu.unicauca.DesingPatterns.domain.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ASUS
 */
public class PriorityProjectTest {
    
   @Test
    public void testGetDescriptionAddsHighPriorityTag() {
        Project normalProject = new Project("Sistema de Ventas", "Implementación del backend");
        Project highPriorityProject = new PriorityProject(normalProject);

        String result = highPriorityProject.getDescription();

        assertEquals("Implementación del backend [High Priority]", result);
    }

    @Test
    public void testTitleRemainsTheSame() {
 
        Project normalProject = new Project("App Móvil", "Desarrollo del frontend");
        Project highPriorityProject = new PriorityProject(normalProject);

        String result = highPriorityProject.getTitle();

        assertEquals("App Móvil", result);
    }

    @Test
    public void testMultipleDecorators() {
       
        Project base = new Project("Portal Web", "Diseño UI");
        Project highPriority = new PriorityProject(base);
        Project highPriorityAgain = new PriorityProject(highPriority); // decorado dos veces

        assertEquals("Diseño UI [High Priority] [High Priority]", highPriorityAgain.getDescription());
    }
    
}
