/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway.exceptions;

import homeway.StudentGetter;

public class NoServicesException extends Exception {
    private StudentGetter student;
    public NoServicesException(StudentGetter student) {
        this.student = student;
    }
    public String getStudentRealName() {
        return student.getName();
    }
    
}