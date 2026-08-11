import java.util.List;

public class OfferEngine {
    private final List<Rule> rules;

    public OfferEngine(List<Rule> rules) {
        this.rules = rules;
    }

    boolean isApplicable(OfferContext Context){

        for(Rule rule: rules){
            if(!rule.evaluate(Context))return false;
        }
        return true;
    }
}
