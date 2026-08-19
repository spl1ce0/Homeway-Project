package homeway;

import dataStructures.Predicate;
import java.io.Serializable;

/**
 * IsFromCountry Predicate
 * A predicate that filters students based on their country of origin.
 * Used to iterate only over students from a specific country.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
class IsFromCountry implements Predicate<Student>, Serializable {

    private String country;

    /**
     * Constructor for IsFromCountry.
     * @param country - The country name to filter by
     */
    public IsFromCountry(String country){
        this.country=country;
    }

    @Override
    public boolean check(Student elem) {
        if (elem==null || elem.getOriginCountry()==null)
            return false;
        return elem.getOriginCountry().equalsIgnoreCase(country);
    }
}