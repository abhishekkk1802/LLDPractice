public enum UserType {

    STUDENT(3,2),
    STAFF(10,1);

    private final int maxBorrowedLimit;
    private final double finePerDay;

    private
    UserType(int maxBorrowedLimit, double finePerDay) {
        this.maxBorrowedLimit = maxBorrowedLimit;
        this.finePerDay = finePerDay;
    }

    public int getMaxBorrowedLimit(){
        return maxBorrowedLimit;
    }

    public double getFinePerDay() {
        return finePerDay;
    }
}
