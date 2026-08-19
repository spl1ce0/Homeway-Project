package homeway;

import dataStructures.Comparator;
import java.io.Serializable;

/**
 * CheaperComparator Class
 * A comparator for Services that orders them based on their effective price.
 * Orders from cheapest to most expensive (ascending order of price).
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class CheaperComparator implements Comparator<Service>, Serializable {

    @Override
    public int compare(Service s1, Service s2) {
        double price1 = s1.getEffectivePrice();
        double price2 = s2.getEffectivePrice();

        return Double.compare(price1, price2);
    }
}