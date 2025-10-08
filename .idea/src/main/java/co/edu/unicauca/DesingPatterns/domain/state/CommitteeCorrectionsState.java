package co.edu.unicauca.DesingPatterns.domain.state;

public class CommitteeCorrectionsState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new InCommitteeEvaluationState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        int n = ctx.getIntentosCorreccion() + 1;
        ctx.setIntentosCorreccion(n);
        if (n >= 3) {
            System.out.println("Supero 3 correcciones -> rechazado definitivo.");
            ctx.setEstadoActual(new DefinitivelyRejectedState());
        } else {
            System.out.println("Devuelto para correccion. Intento " + n);
        }
    }

    @Override
    public String nombre() { return "CorreccionesComite"; }
}