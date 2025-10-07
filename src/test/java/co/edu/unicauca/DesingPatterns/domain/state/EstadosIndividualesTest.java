package co.edu.unicauca.DesingPatterns.domain.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstadosIndividualesTest {

    @Test
    public void testInicioState() {
        InitialState estado = new InitialState();
        ProjectDegree proyecto = new ProjectDegree("Test", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        assertEquals("Inicio", estado.nombre());
        
        estado.avanzar(context);
        assertEquals("FormatoADiligenciado", context.getEstadoActual().nombre());
    }

    @Test
    public void testEnEvaluacionComiteStateProbabilidades() {
        InCommitteeEvaluationState estado = new InCommitteeEvaluationState();
        ProjectDegree proyecto = new ProjectDegree("Test Probabilidades", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Forzar estado de evaluacion
        context.setEstadoActual(new InCommitteeEvaluationState());
        
        estado.avanzar(context);
        
        String estadoResultante = context.getEstadoActual().nombre();
        assertTrue(estadoResultante.equals("AceptadoPorComite") || 
                  estadoResultante.equals("CorreccionesComite"));
    }

    @Test
    public void testSustentacionPublicaState() {
        PublicDefenseState estado = new PublicDefenseState();
        ProjectDegree proyecto = new ProjectDegree("Sustentacion Test", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        context.setEstadoActual(new PublicDefenseState());
        
        estado.avanzar(context);
        
        String estadoResultante = context.getEstadoActual().nombre();
        assertTrue(estadoResultante.equals("SustentacionAprobada") || 
                  estadoResultante.equals("SustentacionRechazada"));
    }

    @Test
    public void testCorreccionesComiteStateAvanzar() {
        CommitteeCorrectionsState estado = new CommitteeCorrectionsState();
        ProjectDegree proyecto = new ProjectDegree("Correcciones Test", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        context.setEstadoActual(new CommitteeCorrectionsState());
        
        estado.avanzar(context);
        assertEquals("EnEvaluacionComite", context.getEstadoActual().nombre());
    }

    @Test
    public void testAceptadoPorComiteState() {
        AcceptedByCommitteeState estado = new AcceptedByCommitteeState();
        ProjectDegree proyecto = new ProjectDegree("Aceptado Test", "Investigacion");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        context.setEstadoActual(new AcceptedByCommitteeState());
        
        estado.avanzar(context);
        assertEquals("EscribiendoAnteproyecto", context.getEstadoActual().nombre());
    }

    @Test
    public void testFlujoCompletoHastaSustentacion() {
        ProjectDegree proyecto = new ProjectDegree("Flujo Completo", "Desarrollo");
        ProjectStateContext context = new ProjectStateContext(proyecto);
        
        // Simular flujo completo hasta sustentacion
        context.avanzar(); // Inicio -> FormatoA
        context.avanzar(); // FormatoA -> Coordinador
        context.avanzar(); // Coordinador -> EvaluacionComite
        
        // Forzar aceptacion para continuar flujo
        context.setEstadoActual(new AcceptedByCommitteeState());
        context.avanzar(); // Aceptado -> Anteproyecto
        context.avanzar(); // Anteproyecto -> Jefatura
        context.avanzar(); // Jefatura -> Desarrollo
        context.avanzar(); // Desarrollo -> Finalizado
        context.avanzar(); // Finalizado -> Decanatura
        context.avanzar(); // Decanatura -> FechaSustentacion
        context.avanzar(); // FechaSustentacion -> SustentacionPublica
        
        assertEquals("SustentacionPublica", context.getEstadoActual().nombre());
    }
}