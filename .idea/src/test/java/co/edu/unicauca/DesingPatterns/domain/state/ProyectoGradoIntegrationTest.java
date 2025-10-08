package co.edu.unicauca.DesingPatterns.domain.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProyectoGradoIntegrationTest {

    private ProjectDegree proyecto;
    private ProjectStateContext context;

    @BeforeEach
    public void setUp() {
        proyecto = new ProjectDegree("Proyecto Integration Test", "Investigacion");
        context = new ProjectStateContext(proyecto);
    }

    @Test
    public void testCreacionProyecto() {
        assertNotNull(proyecto);
        assertNotNull(context);
        assertEquals("Proyecto Integration Test", proyecto.getTitulo());
        assertEquals("Investigacion", proyecto.getModalidad());
        assertEquals("Inicio", proyecto.getEstadoActual());
    }

    @Test
    public void testTransicionesEstado() {
        // Verificar estado inicial
        assertEquals("Inicio", context.getEstadoActual().nombre());
        assertEquals("Inicio", proyecto.getEstadoActual());

        // Avanzar estados
        context.avanzar();
        assertEquals("FormatoADiligenciado", context.getEstadoActual().nombre());
        assertEquals("FormatoADiligenciado", proyecto.getEstadoActual());

        context.avanzar();
        assertEquals("PresentadoAlCoordinador", context.getEstadoActual().nombre());
        assertEquals("PresentadoAlCoordinador", proyecto.getEstadoActual());
    }

    @Test
    public void testIntentosCorreccionPersistencia() {
        // Configurar estado de correcciones
        context.setEstadoActual(new CommitteeCorrectionsState());
        
        // Realizar correcciones
        context.rechazar("Primer intento");
        assertEquals(1, context.getIntentosCorreccion());
        
        context.rechazar("Segundo intento");
        assertEquals(2, context.getIntentosCorreccion());
        
        context.rechazar("Tercer intento");
        assertEquals(3, context.getIntentosCorreccion());
        assertEquals("RechazadoDefinitivo", context.getEstadoActual().nombre());
    }

    @Test
    public void testTodosLosEstadosExisten() {
        // Verificar que podemos instanciar todos los estados
        assertDoesNotThrow(() -> {
            new InitialState();
            new FormAFilledState();
            new SubmittedToCoordinatorState();
            new InCommitteeEvaluationState();
            new AcceptedByCommitteeState();
            new CommitteeCorrectionsState();
            new DefinitivelyRejectedState();
            new WritingProposalState();
            new SubmittedToHeadquartersState();
            new InDevelopmentState();
            new CompletedState();
            new SubmittedToDeanState();
            new DefenseDateScheduledState();
            new PublicDefenseState();
            new DefenseApprovedState();
            new DefenseRejectedState();
            new ResolutionApprovedState();
            new ClearanceIssuedState();
        });
    }

    @Test
    public void testMostrarEstado() {
        // Verificar que el metodo mostrar no lanza excepciones
        assertDoesNotThrow(() -> {
            context.mostrar();
        });
        
        context.avanzar();
        assertDoesNotThrow(() -> {
            context.mostrar();
        });
    }
}
