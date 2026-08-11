public class CartItem {
    private String itemId;
    private Category category;
    private double price;
    private int quantity;

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getItemId() {
        return itemId;
    }
}
