package homeway;

import homeway.exceptions.*;
import java.io.Serializable;

/**
 * LeisureClass
 * Represents a Leisure service.
 * It does not have a capacity limit but offers a discount percentage.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class LeisureClass extends AbstractService implements Serializable {
    private int discount;

    /**
     * Constructor for LeisureClass.
     * @param name - Name of the leisure spot
     * @param type - Type of service (LEISURE)
     * @param lat - Latitude
     * @param lon - Longitude
     * @param price - Base price
     * @param value - Discount percentage (0-100)
     * @throws InvalidDiscountPrice - if discount is not between 0 and 100
     */
    public LeisureClass(String name, ServiceType type, long lat, long lon, int price, int value) throws InvalidDiscountPrice{
        super(name, type, lat, lon, price);
        if (value < 0 || value > 100) throw new InvalidDiscountPrice();
        this.discount = value;
    }
    
    /**
     * Returns the discount percentage offered by this service.
     * @return Discount percentage
     */
    public int getDiscount() {
        return this.discount;
    }

    @Override
    public double getEffectivePrice() {
        return this.getPrice() * (1 - (this.getDiscount() / 100.0));
    }
}