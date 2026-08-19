package homeway;

import dataStructures.Comparator;
import java.io.Serializable;

/**
 * StudentsComparator Class
 * A comparator for Students that orders them alphabetically by name.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class StudentsComparator implements Comparator<Student> , Serializable {
    
    @Override
    public int compare(Student student1, Student student2) {
        return student1.getName().compareTo(student2.getName());
    }
}