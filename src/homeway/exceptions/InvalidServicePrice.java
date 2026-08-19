/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
package homeway.exceptions;

import homeway.ServiceType;

public class InvalidServicePrice extends Exception {
    private ServiceType type;
    public InvalidServicePrice(ServiceType type) {
        this.type = type;
    }
    public ServiceType getType() {
        return type;
    }
}

    

