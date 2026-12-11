import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

    public class ShipItTest {

        @Test
        void shouldCalculateStandardParcelCost() {
            StandardParcel parcel = new StandardParcel("Книга", 5, "Тверь", 10);

            assertEquals(10, parcel.calculateDeliveryCost());
        }

        @Test
        void shouldCalculateFragileParcelCost() {
            FragileParcel parcel = new FragileParcel("Ваза", 3, "Тверь", 10);

            assertEquals(12, parcel.calculateDeliveryCost());
        }

        @Test
        void shouldCalculatePerishableParcelCost() {
            PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Тверь", 10, 2);

            assertEquals(6, parcel.calculateDeliveryCost());
        }

        @Test
        void shouldReturnZeroCostForZeroWeight() {
            StandardParcel standard = new StandardParcel("Книга", 0, "Тверь", 10);
            FragileParcel fragile = new FragileParcel("Ваза", 0, "Тверь", 10);
            PerishableParcel perishable = new PerishableParcel("Пирог", 0, "Тверь", 10, 2);

            assertEquals(0, standard.calculateDeliveryCost());
            assertEquals(0, fragile.calculateDeliveryCost());
            assertEquals(0, perishable.calculateDeliveryCost());
        }

        @Test
        void shouldBeFreshBeforeLastAllowedDay() {
            PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Тверь", 10, 2);

            assertFalse(parcel.isExpired(11));
        }

        @Test
        void shouldBeFreshOnLastAllowedDay() {
            PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Тверь", 10, 2);

            assertFalse(parcel.isExpired(12));
        }

        @Test
        void shouldBeExpiredAfterLastAllowedDay() {
            PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Тверь", 10, 2);

            assertTrue(parcel.isExpired(13));
        }

        @Test
        void shouldAddParcelBelowWeightLimit() {
            ParcelBox<StandardParcel> box = new ParcelBox<>(10);
            StandardParcel book = new StandardParcel("Книга", 4, "Тверь", 10);

            boolean added = box.addParcel(book);

            assertTrue(added);
            assertEquals(List.of(book), box.getAllParcels());
        }

        @Test
        void shouldAddParcelWhenTotalWeightEqualsLimit() {
            ParcelBox<StandardParcel> box = new ParcelBox<>(10);
            StandardParcel book = new StandardParcel("Книга", 4, "Тверь", 10);
            StandardParcel album = new StandardParcel("Альбом", 6, "Тверь", 10);
            box.addParcel(book);

            boolean added = box.addParcel(album);

            assertTrue(added);
            assertEquals(List.of(book, album), box.getAllParcels());
        }

        @Test
        void shouldRejectParcelWhenTotalWeightExceedsLimit() {
            ParcelBox<StandardParcel> box = new ParcelBox<>(10);
            StandardParcel book = new StandardParcel("Книга", 4, "Тверь", 10);
            StandardParcel album = new StandardParcel("Альбом", 7, "Тверь", 10);
            box.addParcel(book);

            boolean added = box.addParcel(album);

            assertFalse(added);
            assertEquals(List.of(book), box.getAllParcels());
        }
    }

