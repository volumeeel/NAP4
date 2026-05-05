import java.util.Scanner;

public class ParkingMenu {
    private static final Scanner scanner = new Scanner(System.in);
    private static Parking parking;

    public static void run() {
        System.out.print("Количество мест на стоянке: ");
        int size = readInt();
        parking = new Parking(size);

        while (true) {
            System.out.println("\n--- Автостоянка ---");
            System.out.println("1. Приезд машины");
            System.out.println("2. Отъезд машины");
            System.out.println("3. Состояние стоянки");
            System.out.println("0. Назад");
            System.out.print("> ");
            switch (scanner.nextLine().trim()) {
                case "1" -> {
                    System.out.print("Номер машины: ");
                    String plate = scanner.nextLine().trim();
                    System.out.print("Желаемое место (0-" + (size - 1) + "): ");
                    parking.arrive(readInt(), plate);
                }
                case "2" -> {
                    System.out.print("Номер машины: ");
                    parking.leave(scanner.nextLine().trim());
                }
                case "3" -> parking.printStatus();
                case "0" -> { return; }
                default  -> System.out.println("Неверный выбор.");
            }
        }
    }

    private static int readInt() {
        while (true) {
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Введите целое число: "); }
        }
    }
}