package model.shop;

/** @author Ali Ibrahim (22408428) */
public class Supplement extends ShopItem {

    private int monthsToExpiry;

    public Supplement(String code, String name, double basePrice, int stock, int monthsToExpiry)
            throws ShopException {
        super(code, name, basePrice, stock);
        setMonthsToExpiry(monthsToExpiry);
    }

    public int getMonthsToExpiry() {
        return monthsToExpiry;
    }

    public void setMonthsToExpiry(int monthsToExpiry) throws ShopException {
        if (monthsToExpiry < 0 || monthsToExpiry > 36) {
            throw new ShopException("Months to expiry must be between 0 and 36.");
        }
        this.monthsToExpiry = monthsToExpiry;
    }

    @Override
    public double calculateSellingPrice() {
        double price = getBasePrice() * 1.10;
        if (monthsToExpiry <= 1) {
            price = price / 2;
        }
        return price;
    }

    @Override
    public String getType() {
        return "Supplement";
    }

    @Override
    public String toCsvLine() {
        return "SUPPLEMENT," + getCode() + "," + getName() + "," + getBasePrice() + ","
                + getStock() + "," + monthsToExpiry;
    }
}
