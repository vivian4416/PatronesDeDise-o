package co.edu.unicauca.DesingPatterns.domain.state;

public class FormAFilledState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new SubmittedToCoordinatorState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Formato aun no presentado al coordinador.");
    }

    @Override
    public String nombre() { return "FormatoADiligenciado"; }
}