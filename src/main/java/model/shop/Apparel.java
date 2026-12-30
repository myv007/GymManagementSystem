package model.shop;

/** @author Ali Ibrahim (22408428) */
public class Apparel extends ShopItem {

    private String size;

    public Apparel(String code, String name, double basePrice, int stock, String size)
            throws ShopException {
        super(code, name, basePrice, stock);
        setSize(size);
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) throws ShopException {
        if (size == null) {
            throw new ShopException("Size must be S, M, L or XL.");
        }
        String capitals = size.trim().toUpperCase();
        if (!capitals.equals("S") && !capitals.equals("M")
                && !capitals.equals("L") && !capitals.equals("XL")) {
            throw new ShopException("Size must be S, M, L or XL.");
        }
        this.size = capitals;
    }

    @Override
    public double calculateSellingPrice() {
        if (getStock() > 50) {
            return getBasePrice() * 0.8;
        }
        return getBasePrice();
    }

    @Override
    public String getType() {
        return "Apparel";
    }

    @Override
    public String toCsvLine() {
        return "APPAREL," + getCode() + "," + getName() + "," + getBasePrice() + ","
                + getStock() + "," + size;
    }
}
