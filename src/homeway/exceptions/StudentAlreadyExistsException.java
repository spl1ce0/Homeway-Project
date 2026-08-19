/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway.exceptions;

import homeway.Student;
import homeway.StudentGetter;

public class StudentAlreadyExistsException extends Exception {
    private Student student;
    public StudentAlreadyExistsException(Student student) {
        this.student = student;
    }

    public String getStudentRealName() {
        return student.getName();
    }
}