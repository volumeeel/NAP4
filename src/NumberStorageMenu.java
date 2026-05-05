import java.util.Scanner;

public class NumberStorageMenu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final NumberStorage storage = new NumberStorage();

    public static void run() {
        while (true) {
            System.out.println("\n--- Хранилище чисел ---");
            System.out.println("1. Добавить число");
            System.out.println("2. Удалить число");
            System.out.println("3. Найти ближайшее");
            System.out.println("4. Показать все");
            System.out.println("0. Назад");
            System.out.print("> ");
            switch (scanner.nextLine().trim()) {
                case "1" -> { System.out.print("Число: "); storage.add(readInt()); }
                case "2" -> { System.out.print("Число: "); storage.remove(readInt()); }
                case "3" -> { System.out.print("Целевое число: "); storage.findClosest(readInt()); }
                case "4" -> storage.printAll();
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