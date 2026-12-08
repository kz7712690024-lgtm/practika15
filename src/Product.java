public final class Product {
    private final String code;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product(String code, String name, String category, double price, int stock) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("code is blank");
        }
        this.code = code.trim();
        setName(name);
        setCategory(category);
        changePrice(price);
        changeStock(stock);
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is blank");
        }
        this.name = name.trim();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("category is blank");
        }
        this.category = category.trim();
    }

    public double getPrice() {
        return price;
    }

    public void changePrice(double newPrice) {
        if (!Double.isFinite(newPrice) || newPrice < 0) {
            throw new IllegalArgumentException("invalid price");
        }
        this.price = newPrice;
    }

    public int getStock() {
        return stock;
    }

    public void changeStock(int newStock) {
        if (newStock < 0) {
            throw new IllegalArgumentException("invalid stock");
        }
        this.stock = newStock;
    }
}