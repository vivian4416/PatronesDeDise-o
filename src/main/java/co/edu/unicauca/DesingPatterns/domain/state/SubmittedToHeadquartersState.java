package co.edu.unicauca.DesingPatterns.domain.state;

public class SubmittedToHeadquartersState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new InDevelopmentState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Jefatura devuelve para correcciones.");
    }

    @Override
    public String nombre() { return "PresentadoJefatura"; }
}