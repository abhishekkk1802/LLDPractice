import java.util.*;

//List applicable offers API (input user details including location, return a list of applicable offers)
public class OfferService {
    private final List<Offer> offers;
    private SegmentService segmentService;
    private OfferEngine offerEngine;
    private DiscountStrategyFactory discountStrategyFactory;

    public OfferService(List<Offer> offers) {
        this.offers = offers;
    }


    public List<Offer> listApplicableOffers(User user){
            List<Offer> cityOffers = offers.stream()
                    .filter(o->o.getCity().equals(user.getCity()))
                    .toList();

            Set<String> segmentIds = new HashSet<>();

            for(Offer offer: cityOffers){
                segmentIds.addAll(offer.segmentIds);
            }

            Map<String, Boolean> segmentMap = segmentService.checkSegments(user.getUserId(), new ArrayList<>(segmentIds));

            List<Offer> applicableOffers = new ArrayList<>();

            for(Offer offer:cityOffers){
                OfferContext context = new OfferContext();

                context.setOffer(offer);
                context.setSegmentMap(segmentMap);
                context.setUser(user);

                if(offerEngine.isApplicable(context)){
                    applicableOffers.add(offer);
                }
            }

            return applicableOffers;
    }

    public Cart applyOffer(String offerId, Cart cart){
        Offer offer = (Offer) offers.stream()
                .filter(o -> o.getOfferId().equals(offerId));

        Map<String, Boolean> segmentMap = segmentService.checkSegments(cart.getUser().getUserId(),offer.getSegmentIds());

        OfferContext context = new OfferContext();

        context.setOffer(offer);
        context.setUser(cart.getUser());
        context.setSegmentMap(segmentMap);
        context.setRedemptionCount(getRedemptionCount(cart.getUser(),offer));
        context.setCart(cart);

        if(offerEngine.isApplicable(context)){
            DiscountStrategy strategy = discountStrategyFactory.getStrategy(offer.getDiscountType());

            double discount = strategy.calculate(cart,offer);

            cart.setTotalAmount(cart.getTotalAmount()-discount);
        }

        return cart;
    }

}
