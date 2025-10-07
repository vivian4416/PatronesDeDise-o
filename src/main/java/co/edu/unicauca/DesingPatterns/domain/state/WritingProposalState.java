package co.edu.unicauca.DesingPatterns.domain.state;

public class WritingProposalState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new SubmittedToHeadquartersState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Devuelto para correcciones de anteproyecto.");
    }

    @Override
    public String nombre() { return "EscribiendoAnteproyecto"; }
}