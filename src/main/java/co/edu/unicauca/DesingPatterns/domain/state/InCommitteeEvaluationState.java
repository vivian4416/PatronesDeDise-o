package co.edu.unicauca.DesingPatterns.domain.state;

public class InCommitteeEvaluationState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        double rand = Math.random();
        if (rand < 0.70) {
            ctx.setEstadoActual(new AcceptedByCommitteeState());
        } else {
            ctx.setEstadoActual(new CommitteeCorrectionsState());
        }
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        ctx.setEstadoActual(new DefinitivelyRejectedState());
    }

    @Override
    public String nombre() { return "EnEvaluacionComite"; }
}