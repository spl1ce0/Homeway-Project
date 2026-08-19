/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
package homeway.exceptions;
import homeway.Service;

public class ServiceAlreadyExists extends Exception {
    private Service service;
    public ServiceAlreadyExists(Service service) {
        this.service = service;
    }
    public Service getService() {
        return service;
    }
}
    

