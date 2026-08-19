/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
package homeway.exceptions;

import homeway.ServiceGetter;

public class ServiceDoesNotControl extends Exception {
    ServiceGetter service;
    public ServiceDoesNotControl(ServiceGetter service) {
        this.service = service;
    }
    public String getServiceRealName(){
        return service.getName();
    }
    
}
    

