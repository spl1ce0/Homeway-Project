/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
package homeway.exceptions;

import homeway.ServiceGetter;

public class ServiceIsFullException extends Exception {
    ServiceGetter service;
    public ServiceIsFullException(ServiceGetter service) {
        this.service = service;
    }
    public String getServiceRealName(){
        return service.getName();
    }
}
    

