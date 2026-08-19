package homeway;

/**
 * GoRecord
 * A data record that captures the result of a "go" operation (student movement).
 * @param student The student object after the move
 * @param isDistracted A boolean indicating if the student got distracted during the move
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public record GoRecord(StudentGetter student, boolean isDistracted) {}