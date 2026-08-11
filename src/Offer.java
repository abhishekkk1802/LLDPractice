import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Offer
{
    private String offerId;
    private String name;
    private OfferType offerType;
    private DiscountType discountType;
    private double discountValue;
    private Category category;
    private String superMktId;
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private int maxDailyRedeemPerUser;
    List<String> segmentIds;


    public DiscountType getDiscountType() {
        return discountType;
    }

    public double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(double discountValue) {
        this.discountValue = discountValue;
    }

    public int getMaxDailyRedeemPerUser() {
        return maxDailyRedeemPerUser;
    }

    public void setMaxDailyRedeemPerUser(int maxDailyRedeemPerUser) {
        this.maxDailyRedeemPerUser = maxDailyRedeemPerUser;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getOfferId() {
        return offerId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setOfferId(String offerId) {
        this.offerId = offerId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setStartTime(Time startTime) {
        this.startTime = startTime.toLocalTime();
    }

    public void setEndTime(Time endTime) {
        this.endTime = endTime.toLocalTime();
    }

    public void setCity(String city){
        this.city=this.city;
    }
    public String getCity() {
        return city;
    }

    public List<String> getSegmentIds() {
        return segmentIds;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getSuperMktId() {
        return superMktId;
    }

    public void setSuperMktId(String superMktId) {
        this.superMktId = superMktId;
    }
}
//Design an offer service for delivery service like Dunzo
//
//Problem Statement
//
//
//
//Multi-category supported (Grocery, Medical, Electronics)
//Two kinds of discount type (% off & rupees off)
//Offer is kind of two types
//Applicable on a category (For ex: Rs 10 off on chocolates)
//Applicable on Supermarket (10% off on More supermarket across all categories)
//Offer is applicable to a particular city
//Offer has a validity period like start_date, end_date, start_time & end_time. For ex: 05 Sep - 25 Sep, 06:00 AM - 11:00 PM
//Offer has a max_daily_redeem_count_per_user
//Offer is returned based on user segments:
//E.g.: parents, college_goers, parents_with_schoolchildren, smokers, alcohol_consumers
//Assume an external API that returns the list of available segments
//Assume an external API that takes {user_id, segment_ids} returns {segment_id: true/false} (if the user is present in the segment or not)
//Requirements
//
//
//
//List applicable offers API (input user details including location, return a list of applicable offers)
//Apply offer API (input cart details & offer id, return cart details with the offer applied)