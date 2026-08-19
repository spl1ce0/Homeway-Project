/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway.exceptions;

import homeway.StudentGetter;

public class StudentAlreadyAtServiceException extends Exception {
    private StudentGetter student;
    public StudentAlreadyAtServiceException(StudentGetter student) {
        this.student = student;
    }
    public String getStudentRealName() {
        return student.getName();
    }

}