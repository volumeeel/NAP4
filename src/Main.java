import java.util.Scanner;

public class Main {
    private static final Scanner      scanner = new Scanner(System.in);
    private static final MusicManager manager = new MusicManager();
    private static final String       ADMIN_PASS = "admin123";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
            System.out.println("1. Музыкальная коллекция");
            System.out.println("2. Хранилище чисел");
            System.out.println("3. Автостоянка");
            System.out.println("0. Выход");
            System.out.print("> ");
            switch (scanner.nextLine().trim()) {
                case "1" -> musicMenu();
                case "2" -> NumberStorageMenu.run();
                case "3" -> ParkingMenu.run();
                case "0" -> { System.out.println("Выход."); return; }
                default  -> System.out.println("Неверный выбор.");
            }
        }
    }

    private static void musicMenu() {
        while (true) {
            System.out.println("\n--- МУЗЫКАЛЬНАЯ КОЛЛЕКЦИЯ ---");
            System.out.println("1.  Добавить песню");
            System.out.println("2.  Добавить альбом");
            System.out.println("3.  Добавить подкаст");
            System.out.println("4.  Просмотреть коллекцию");
            System.out.println("5.  Поиск по названию");
            System.out.println("6.  Поиск по исполнителю");
            System.out.println("7.  Фильтр по типу");
            System.out.println("8.  Фильтр по длительности");
            System.out.println("9.  Комбинированный фильтр");
            System.out.println("10. Сортировка");
            System.out.println("11. Статистика");
            System.out.println("12. Топ-N по длительности");
            System.out.println("13. Топ-N исполнителей");
            System.out.println("14. Жанры");
            System.out.println("15. Воспроизвести все");
            System.out.println("16. Скачать все");
            System.out.println("17. Журнал операций");
            System.out.println("18. Сохранить (CSV)");
            System.out.println("19. Загрузить (CSV)");
            System.out.println("20. Администратор");
            System.out.println("0.  Назад");
            System.out.print("> ");

            switch (scanner.nextLine().trim()) {
                case "1"  -> addSong();
                case "2"  -> addAlbum();
                case "3"  -> addPodcast();
                case "4"  -> manager.printAll();
                case "5"  -> { System.out.print("Название: "); manager.searchByTitle(scanner.nextLine()); }
                case "6"  -> { System.out.print("Исполнитель: "); manager.searchByArtist(scanner.nextLine()); }
                case "7"  -> { System.out.print("Тип (Song/Album/Podcast): "); manager.filterByType(scanner.nextLine()); }
                case "8"  -> filterByDuration();
                case "9"  -> combinedFilter();
                case "10" -> sortMenu();
                case "11" -> manager.statistics();
                case "12" -> { System.out.print("N: "); manager.topNByDuration(readInt()); }
                case "13" -> { System.out.print("N: "); manager.topNArtists(readInt()); }
                case "14" -> manager.printGenres();
                case "15" -> manager.playAll();
                case "16" -> manager.downloadAll();
                case "17" -> manager.printJournal();
                case "18" -> manager.saveCsv();
                case "19" -> manager.loadCsv();
                case "20" -> adminMenu();
                case "0"  -> { return; }
                default   -> System.out.println("Неверный выбор.");
            }
        }
    }

    private static void addSong() {
        System.out.print("Название: ");      String title  = scanner.nextLine();
        System.out.print("Исполнитель: ");   String artist = scanner.nextLine();
        System.out.print("Длительность (сек): "); int dur  = readInt();
        System.out.print("Жанр: ");          String genre  = scanner.nextLine();
        manager.add(new Song(title, artist, dur, genre));
    }

    private static void addAlbum() {
        System.out.print("Название: ");           String title  = scanner.nextLine();
        System.out.print("Исполнитель: ");        String artist = scanner.nextLine();
        System.out.print("Длительность (сек): "); int dur       = readInt();
        System.out.print("Жанр: ");               String genre  = scanner.nextLine();
        System.out.print("Кол-во треков: ");      int count     = readInt();
        manager.add(new Album(title, artist, dur, genre, count));
    }

    private static void addPodcast() {
        System.out.print("Название: ");           String title  = scanner.nextLine();
        System.out.print("Канал: ");              String artist = scanner.nextLine();
        System.out.print("Длительность (сек): "); int dur       = readInt();
        System.out.print("Ведущий: ");            String host   = scanner.nextLine();
        System.out.print("Тема: ");               String topic  = scanner.nextLine();
        manager.add(new Podcast(title, artist, dur, host, topic));
    }

    private static void filterByDuration() {
        System.out.print("Мин (сек): "); int min = readInt();
        System.out.print("Макс (сек): "); int max = readInt();
        manager.filterByDuration(min, max);
    }

    private static void combinedFilter() {
        System.out.print("Тип (Enter=любой): ");       String type   = scanner.nextLine().trim();
        System.out.print("Мин длительность (сек): ");  int min       = readInt();
        System.out.print("Макс длительность (сек): "); int max       = readInt();
        System.out.print("Исполнитель (Enter=любой): "); String artist = scanner.nextLine().trim();
        manager.combinedFilter(type, min, max, artist);
    }

    private static void sortMenu() {
        System.out.println("Поле: 1-название, 2-исполнитель, 3-длительность");
        System.out.print("> "); String field = scanner.nextLine().trim();
        System.out.print("Порядок (1-ASC, 2-DESC): ");
        boolean asc = scanner.nextLine().trim().equals("1");
        switch (field) {
            case "1" -> manager.sortByTitle(asc);
            case "2" -> manager.sortByArtist(asc);
            case "3" -> manager.sortByDuration(asc);
            default  -> System.out.println("Неверный выбор.");
        }
    }

    private static void adminMenu() {
        System.out.print("Пароль: ");
        if (!scanner.nextLine().equals(ADMIN_PASS)) { System.out.println("Неверный пароль."); return; }
        System.out.println("1. Удалить  2. Редактировать");
        System.out.print("> ");
        switch (scanner.nextLine().trim()) {
            case "1" -> {
                manager.printAll();
                System.out.print("Индекс: ");
                manager.remove(readInt());
            }
            case "2" -> {
                manager.printAll();
                System.out.print("Индекс: ");      int idx    = readInt();
                System.out.print("Исполнитель: "); String art = scanner.nextLine();
                System.out.print("Название: ");    String ttl = scanner.nextLine();
                manager.edit(idx, art, ttl);
            }
            default -> System.out.println("Неверный выбор.");
        }
    }

    private static int readInt() {
        while (true) {
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Введите целое число: "); }
        }
    }
}