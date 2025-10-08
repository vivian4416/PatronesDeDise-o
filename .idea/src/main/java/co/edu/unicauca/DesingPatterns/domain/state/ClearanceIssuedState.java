package co.edu.unicauca.DesingPatterns.domain.state;

public class ClearanceIssuedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        System.out.println("Proyecto concluido: paz y salvo emitido.");
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Proceso ya cerrado.");
    }

    @Override
    public String nombre() { return "PazYsalvoEmitido"; }
}