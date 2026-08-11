public class CategoryRule implements Rule{

    @Override
    public boolean evaluate(OfferContext context) {

        Offer offer = context.getOffer();
        Cart cart = context.getCart();

        Category category = offer.getCategory();

        for(CartItem item: cart.getItems()){
            if(item.getCategory()==category)return true;
        }

        return false;
    }
}
