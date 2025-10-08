package co.edu.unicauca.DesingPatterns.domain.state;

public class AcceptedByCommitteeState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new WritingProposalState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("El proyecto ya fue aceptado.");
    }

    @Override
    public String nombre() { return "AceptadoPorComite"; }
}