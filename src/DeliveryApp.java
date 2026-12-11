import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackedParcels = new ArrayList<>();

    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(100);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(100);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int command = scanner.nextInt();

            switch (command) {
                case 1:
                    System.out.println("Добавляем посылку");
                    addParcel(scanner);
                    break;
                case 2:
                    System.out.println("Отправляем все посылки");
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateLocation(scanner);
                    break;
                case 5:
                    showBoxContents(scanner);
                    break;
                case 0:
                    System.out.println("Завершаем работу");
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void printMenu() {
        System.out.print("""
                Выберите действие:
                1 — Добавить посылку
                2 — Отправить все посылки
                3 — Посчитать стоимость доставки
                4 — Обновить местоположение
                5 — Показать содержимое коробки
                0 — Завершить
                """);
    }

    private static void addParcel(Scanner scanner) {
        System.out.print("""
                Выберите тип посылки:
                1 — Стандартная
                2 — Хрупкая
                3 — Скоропортящаяся
                """);

        int parcelType = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки:");
        int weight = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день отправки:");
        int sendDay = scanner.nextInt();

        Parcel parcel;

        switch (parcelType) {
            case 1:
                StandardParcel standardParcel = new StandardParcel(
                        description, weight, deliveryAddress, sendDay);
                if (!standardBox.addParcel(standardParcel)) {
                    return;
                }
                parcel = standardParcel;
                break;

            case 2:
                FragileParcel fragileParcel = new FragileParcel(
                        description, weight, deliveryAddress, sendDay);
                if (!fragileBox.addParcel(fragileParcel)) {
                    return;
                }
                trackedParcels.add(fragileParcel);
                parcel = fragileParcel;
                break;

            case 3:
                System.out.println("Введите срок хранения в днях:");
                int timeToLive = scanner.nextInt();

                PerishableParcel perishableParcel = new PerishableParcel(
                        description, weight, deliveryAddress, sendDay, timeToLive);
                if (!perishableBox.addParcel(perishableParcel)) {
                    return;
                }
                parcel = perishableParcel;
                break;

            default:
                System.out.println("Неизвестный тип посылки.");
                return;
        }

        allParcels.add(parcel);
        System.out.println("Посылка добавлена.");
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;

        for (Parcel parcel : allParcels) {
            total += parcel.calculateDeliveryCost();
        }

        System.out.println("Общая стоимость доставки: " + total);
    }

    private static void updateLocation(Scanner scanner) {
        scanner.nextLine();

        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();

        for (Trackable parcel : trackedParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContents(Scanner scanner) {
        System.out.print("""
                Выберите коробку:
                1 — Стандартные посылки
                2 — Хрупкие посылки
                3 — Скоропортящиеся посылки
                """);

        int boxType = scanner.nextInt();
        ParcelBox<?> selectedBox;

        switch (boxType) {
            case 1:
                selectedBox = standardBox;
                break;
            case 2:
                selectedBox = fragileBox;
                break;
            case 3:
                selectedBox = perishableBox;
                break;
            default:
                System.out.println("Неизвестный тип коробки.");
                return;
        }

        List<? extends Parcel> contents = selectedBox.getAllParcels();

        if (contents.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }

        for (Parcel parcel : contents) {
            System.out.println(parcel.getDescription());
        }
    }
}
