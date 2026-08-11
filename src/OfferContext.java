import java.util.Map;

public class OfferContext {
    private Offer offer;
    private User user;
    private  Cart cart;
    private Map<String,Boolean> segmentMap;
    private int redemptionCount;

    public void setOffer(Offer offer){
        this.offer = offer;
    }

    public void setSegmentMap(Map<String, Boolean> segmentMap) {
        this.segmentMap = segmentMap;
    }

    public void setRedemptionCount(int redemptionCount) {
        this.redemptionCount = redemptionCount;
    }

    public void setUser(User user){
        this.user = user;
    }

    public Offer getOffer() {
        return offer;
    }

    public User getUser() {
        return user;
    }

    public int getRedemptionCount() {
        return redemptionCount;
    }

    public Map<String, Boolean> getSegmentMap() {
        return segmentMap;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Cart getCart() {
        return cart;
    }
}
