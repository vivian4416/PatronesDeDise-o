package co.edu.unicauca.DesingPatterns.domain.decorator;

/**
 *
 * @author ASUS
 */
public class PriorityProject extends ProjectDecorator {

    public PriorityProject(Project project) {
        super(project);
    }

    @Override
    public String getDescription() {
        return project.getDescription() + " [High Priority]";
    }

}
