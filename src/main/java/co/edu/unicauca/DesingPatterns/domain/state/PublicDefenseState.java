package co.edu.unicauca.DesingPatterns.domain.state;

public class PublicDefenseState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        double rand = Math.random();
        if (rand < 0.85) {
            ctx.setEstadoActual(new DefenseApprovedState());
        } else {
            ctx.setEstadoActual(new DefenseRejectedState());
        }
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Sustentacipn suspendida.");
    }

    @Override
    public String nombre() { return "SustentacionPublica"; }
}