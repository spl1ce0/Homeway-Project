package homeway;

import java.io.Serializable;

/**
 * AbstractStudent Class
 * Provides the base implementation for all student types in the system.
 * Manages core student data such as name, origin, and location tracking.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public abstract class AbstractStudent implements Student, Serializable {
    private String name;
    private StudentType type;
    private String originCountry;
    private Service home;
    private Service location;

    /**
     * Constructor for AbstractStudent.
     * @param name - Name of the student
     * @param type - Type of the student
     * @param originCountry - Country of origin
     * @param home - Initial home lodging service
     */
    public AbstractStudent(String name, StudentType type, String originCountry, Service home) {
        this.name = name;
        this.type = type;
        this.originCountry = originCountry;
        this.home = home;
        location = home;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public StudentType getType() {
        return type;
    }

    @Override
    public Service getHome() {
        return home;
    }

    @Override
    public Service getLocation() {
        return location;
    }

    @Override
    public String getOriginCountry() {
        return originCountry;
    }

    @Override
    public void setLocation(Service location) {
        this.location = location;
    }

    @Override
    public void setHome(Service home) {
        this.home = home;
    }


}