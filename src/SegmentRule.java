import java.util.Map;

public class SegmentRule implements Rule{

    @Override
    public boolean evaluate(OfferContext context) {
        Offer offer = context.getOffer();
        Map<String, Boolean> segmentMap = context.getSegmentMap();

        for(String segmentId: offer.segmentIds){
            if(segmentMap.get(segmentId).equals(true))return true;
        }

        return false;
    }
}
