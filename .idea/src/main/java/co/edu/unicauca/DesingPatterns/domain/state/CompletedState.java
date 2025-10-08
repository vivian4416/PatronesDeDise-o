package co.edu.unicauca.DesingPatterns.domain.state;

public class CompletedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new SubmittedToDeanState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Se requieren ajustes finales.");
    }

    @Override
    public String nombre() { return "Finalizado"; }
}