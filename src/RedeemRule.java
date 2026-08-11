public class RedeemRule implements Rule{

    @Override
    public boolean evaluate(OfferContext context) {
        Offer offer = context.getOffer();

        int redeem = context.getRedemptionCount();

        return redeem < offer.getMaxDailyRedeemPerUser();
    }
}
