package co.edu.unicauca.DesingPatterns.domain.state;

public class SubmittedToDeanState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new DefenseDateScheduledState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Decanatura devuelve para ajustes.");
    }

    @Override
    public String nombre() { return "PresentadoDecanatura"; }
}