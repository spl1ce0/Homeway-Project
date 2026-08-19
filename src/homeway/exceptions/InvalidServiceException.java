/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway.exceptions;

import homeway.ServiceGetter;

public class InvalidServiceException extends Exception {
    ServiceGetter service;
    public InvalidServiceException(ServiceGetter service) {
        this.service = service;
    }
    public String getServiceRealName(){
        return service.getName();
    }
}