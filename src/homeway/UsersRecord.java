package homeway;

import dataStructures.TwoWayIterator;

/**
 * UsersRecord
 * A data record that groups an iterator of students present in a service with the service's name.
 * Used to return the result of the "users" command.
 * @param iterator An iterator over the students currently in the service
 * @param serviceName The name of the service
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public record UsersRecord(TwoWayIterator<Student> iterator, String serviceName) {}