package co.edu.unicauca.DesingPatterns.domain.decorator;

/**
 *
 * @author ASUS
 */
public abstract class ProjectDecorator extends Project {

    protected Project project;

    public ProjectDecorator(Project project) {
        super(project.getTitle(), project.getDescription());
        this.project = project;
    }

    @Override
    public String getTitle() {
        return project.getTitle();
    }

    @Override
    public String getDescription() {
        return project.getDescription();
    }
}
