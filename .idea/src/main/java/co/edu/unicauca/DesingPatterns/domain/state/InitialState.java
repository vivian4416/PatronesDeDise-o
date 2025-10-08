package co.edu.unicauca.DesingPatterns.domain.state;

public class InitialState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new FormAFilledState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("No hay nada que rechazar aun.");
    }

    @Override
    public String nombre() { return "Inicio"; }
}