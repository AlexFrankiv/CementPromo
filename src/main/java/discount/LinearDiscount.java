package discount;

public class LinearDiscount implements DiscountCalculate {
    private final int startPercent;
    private final int stepPercent;

    public LinearDiscount(int startPercent, int stepPercent) {
        this.startPercent = startPercent;
        this.stepPercent = stepPercent;
    }

    @Override
    public int getDiscountPercent(int orderIndex) {
        int current = startPercent - (stepPercent * orderIndex);
        return Math.max(0, current);
    }
}
