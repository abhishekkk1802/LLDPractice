import java.util.List;

public class Cart {
    private User user;
    private List<CartItem> items;
    private String superMarketId;
    private double totalAmount;

    public User getUser() {
        return user;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getSuperMarketId() {
        return superMarketId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public void setSuperMarketId(String superMarketId) {
        this.superMarketId = superMarketId;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
