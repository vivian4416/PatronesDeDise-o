package co.edu.unicauca.DesingPatterns.domain.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectStateContextTest {

    @Test
    public void testInicioStateAvanzar() {
        ProjectDegree proyecto = new ProjectDegree("Test Project", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        assertEquals("Inicio", context.getEstadoActual().nombre());
        
        context.avanzar();
        assertEquals("FormatoADiligenciado", context.getEstadoActual().nombre());
    }

    @Test
    public void testFlujoCompletoExitoso() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Exitoso", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Avanzar hasta evaluacion de comite
        context.avanzar(); // Inicio -> FormatoA
        context.avanzar(); // FormatoA -> Coordinador
        context.avanzar(); // Coordinador -> EvaluacionComite
        
        assertEquals("EnEvaluacionComite", context.getEstadoActual().nombre());
    }

    @Test
    public void testRechazoEnEvaluacionComite() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Rechazado", "Experimental");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Llegar a evaluacion de comite
        context.avanzar();
        context.avanzar();
        context.avanzar();
        
        // Rechazar directamente
        context.rechazar("No cumple requisitos");
        
        assertEquals("RechazadoDefinitivo", context.getEstadoActual().nombre());
    }

    @Test
    public void testCorreccionesComite() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Correcciones", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Simular llegada a CorreccionesComite
        context.setEstadoActual(new CommitteeCorrectionsState());
        
        assertEquals("CorreccionesComite", context.getEstadoActual().nombre());
        assertEquals(0, context.getIntentosCorreccion());
        
        // Probar primer rechazo
        context.rechazar("Primera correccion");
        assertEquals(1, context.getIntentosCorreccion());
        
        // Probar segundo rechazo
        context.rechazar("Segunda correccion");
        assertEquals(2, context.getIntentosCorreccion());
    }

    @Test
    public void testRechazoDefinitivoPorTresCorrecciones() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Fallido", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Establecer estado de correcciones
        context.setEstadoActual(new CommitteeCorrectionsState());
        
        // Tres rechazos consecutivos
        context.rechazar("Correccion 1");
        context.rechazar("Correccion 2");
        context.rechazar("Correccion 3");
        
        assertEquals("RechazadoDefinitivo", context.getEstadoActual().nombre());
        assertEquals(3, context.getIntentosCorreccion());
    }

    @Test
    public void testSincronizacionEstadoProyecto() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Sincronizado", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        assertEquals("Inicio", proyecto.getEstadoActual());
        
        context.avanzar();
        assertEquals("FormatoADiligenciado", proyecto.getEstadoActual());
        
        context.avanzar();
        assertEquals("PresentadoAlCoordinador", proyecto.getEstadoActual());
    }

    @Test
    public void testEstadosFinalesNoAvanzan() {
        ProjectDegree proyecto = new ProjectDegree("Proyecto Final", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Probar estado PazYsalvoEmitido (final)
        context.setEstadoActual(new ClearanceIssuedState());
        context.avanzar(); // No deberia cambiar de estado
        assertEquals("PazYsalvoEmitido", context.getEstadoActual().nombre());
        
        // Probar estado RechazadoDefinitivo (final)
        context.setEstadoActual(new DefinitivelyRejectedState());
        context.avanzar(); // No deberia cambiar de estado
        assertEquals("RechazadoDefinitivo", context.getEstadoActual().nombre());
    }
}