public class PerishableParcel extends Parcel {
    private final int timeToLive;
    private static final int BASE_RATE = 3;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int getBaseRate() {
        return BASE_RATE;
    }

    public boolean isExpired(int currentDay) {
        return currentDay > getSendDay() + timeToLive;
    }




}
