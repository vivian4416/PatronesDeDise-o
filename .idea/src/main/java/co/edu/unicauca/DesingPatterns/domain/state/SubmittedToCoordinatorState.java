package co.edu.unicauca.DesingPatterns.domain.state;

public class SubmittedToCoordinatorState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new InCommitteeEvaluationState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("El coordinador aun no revisa.");
    }

    @Override
    public String nombre() { return "PresentadoAlCoordinador"; }
}