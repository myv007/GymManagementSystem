package model.shop;

/** @author Ali Ibrahim (22408428) */
public abstract class ShopItem {

    private String code;
    private String name;
    private double basePrice;
    private int stock;

    public ShopItem(String code, String name, double basePrice, int stock) throws ShopException {
        setCode(code);
        setName(name);
        setBasePrice(basePrice);
        setStock(stock);
    }

    public abstract double calculateSellingPrice();

    public abstract String getType();

    public abstract String toCsvLine();

    public double getStockValue() {
        return calculateSellingPrice() * stock;
    }

    // Turns one line of shop.csv back into an object
    public static ShopItem fromCsvLine(String line) throws ShopException {
        String[] parts = line.split(",");
        if (parts.length != 6) {
            throw new ShopException("Unknown line: " + line);
        }

        String type = parts[0];
        String code = parts[1];
        String name = parts[2];
        double basePrice = Double.parseDouble(parts[3]);
        int stock = Integer.parseInt(parts[4]);

        if (type.equals("SUPPLEMENT")) {
            return new Supplement(code, name, basePrice, stock, Integer.parseInt(parts[5]));
        } else if (type.equals("APPAREL")) {
            return new Apparel(code, name, basePrice, stock, parts[5]);
        } else if (type.equals("DRINK")) {
            return new Drink(code, name, basePrice, stock, Integer.parseInt(parts[5]));
        } else {
            throw new ShopException("Unknown line: " + line);
        }
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) throws ShopException {
        if (code == null || code.trim().isEmpty()) {
            throw new ShopException("Code cannot be empty.");
        }
        if (code.contains(",")) {
            throw new ShopException("Code cannot contain a comma.");
        }
        this.code = code.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws ShopException {
        if (name == null || name.trim().isEmpty()) {
            throw new ShopException("Name cannot be empty.");
        }
        if (name.contains(",")) {
            throw new ShopException("Name cannot contain a comma.");
        }
        this.name = name.trim();
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) throws ShopException {
        // Written with ! so that "NaN" (not a number) is refused too
        if (!(basePrice > 0 && basePrice <= 1000)) {
            throw new ShopException("Base price must be more than 0 and at most 1000.");
        }
        this.basePrice = basePrice;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) throws ShopException {
        if (stock < 0) {
            throw new ShopException("Stock cannot be negative.");
        }
        this.stock = stock;
    }
}
