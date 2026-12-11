public class FragileParcel extends Parcel {
    private static final int BASE_RATE = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseRate() {
        return BASE_RATE;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка <<" + getDescription() + ">> обернута в защитную пленку");
        super.packageItem();
    }

}
