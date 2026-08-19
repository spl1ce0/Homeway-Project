/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway.exceptions;

import homeway.StudentGetter;

public class IsThriftyStudentException extends Exception {
    private StudentGetter student;
    public IsThriftyStudentException(StudentGetter student) {
        this.student = student;
    }
    public String getStudentRealName() {
        return student.getName();
    }
    
}
