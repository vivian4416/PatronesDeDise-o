package co.edu.unicauca.DesingPatterns.domain.state;

public class DefenseDateScheduledState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new PublicDefenseState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Consejo reprograma sustentacion.");
    }

    @Override
    public String nombre() { return "FechaSustentacionFijada"; }
}