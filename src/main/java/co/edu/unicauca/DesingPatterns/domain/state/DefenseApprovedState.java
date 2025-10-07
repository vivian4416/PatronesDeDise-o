package co.edu.unicauca.DesingPatterns.domain.state;

public class DefenseApprovedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new ResolutionApprovedState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Imposible: ya fue aprobada la sustentacion.");
    }

    @Override
    public String nombre() { return "SustentacionAprobada"; }
}