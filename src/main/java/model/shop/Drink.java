package model.shop;

/** @author Ali Ibrahim (22408428) */
public class Drink extends ShopItem {

    private static final double BOTTLE_DEPOSIT = 0.25;

    private int volumeMl;

    public Drink(String code, String name, double basePrice, int stock, int volumeMl)
            throws ShopException {
        super(code, name, basePrice, stock);
        setVolumeMl(volumeMl);
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) throws ShopException {
        if (volumeMl < 250 || volumeMl > 2000) {
            throw new ShopException("Volume must be between 250 and 2000 ml.");
        }
        this.volumeMl = volumeMl;
    }

    @Override
    public double calculateSellingPrice() {
        return getBasePrice() + BOTTLE_DEPOSIT;
    }

    @Override
    public String getType() {
        return "Drink";
    }

    @Override
    public String toCsvLine() {
        return "DRINK," + getCode() + "," + getName() + "," + getBasePrice() + ","
                + getStock() + "," + volumeMl;
    }
}
