import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final List<T> parcels = new ArrayList<>();
    private final int maxWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        long totalWeight = parcel.getWeight();

        for (T storedParcel : parcels) {
            totalWeight += storedParcel.getWeight();
        }

        if (totalWeight > maxWeight) {
            System.out.println("Посылка слишком тяжёлая для этой коробки.");
            return false;
        }

        parcels.add(parcel);
        return true;
    }

    public List<T> getAllParcels() {
        return List.copyOf(parcels);
    }
}
