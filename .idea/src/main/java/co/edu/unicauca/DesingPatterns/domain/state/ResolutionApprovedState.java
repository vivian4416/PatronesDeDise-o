package co.edu.unicauca.DesingPatterns.domain.state;

public class ResolutionApprovedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new ClearanceIssuedState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Resolución ya emitida.");
    }

    @Override
    public String nombre() { return "ResolucionAprobada"; }
}