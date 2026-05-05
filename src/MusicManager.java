import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.*;

public class MusicManager {
    private ArrayList<Track>           tracks  = new ArrayList<>();
    private HashMap<String, List<Track>> genres = new HashMap<>();
    private Stack<String>              journal = new Stack<>();

    private static final String CSV_FILE = "music.csv";
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private void log(String msg) {
        String entry = "[" + LocalDateTime.now().format(FMT) + "] " + msg;
        journal.push(entry);
    }

    public void add(Track track) {
        tracks.add(track);
        genres.computeIfAbsent(track.getGenre(), k -> new ArrayList<>()).add(track);
        log("Добавлено: " + track);
        System.out.println("Добавлено: " + track);
    }

    public void remove(int index) {
        if (index < 0 || index >= tracks.size()) { System.out.println("Неверный индекс."); return; }
        Track t = tracks.remove(index);
        genres.getOrDefault(t.getGenre(), new ArrayList<>()).remove(t);
        log("Удалено: " + t);
        System.out.println("Удалено: " + t);
    }

    public void edit(int index, String artist, String title) {
        if (index < 0 || index >= tracks.size()) { System.out.println("Неверный индекс."); return; }
        Track t = tracks.get(index);
        t.setArtist(artist);
        t.setTitle(title);
        log("Редактирование: " + t);
        System.out.println("Обновлено: " + t);
    }

    public void printAll() {
        if (tracks.isEmpty()) { System.out.println("Коллекция пуста."); return; }
        for (int i = 0; i < tracks.size(); i++) System.out.println(i + ". " + tracks.get(i));
    }

    public void searchByTitle(String query) {
        List<Track> res = tracks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        res.forEach(System.out::println);
        if (res.isEmpty()) System.out.println("Не найдено.");
    }

    public void searchByArtist(String query) {
        List<Track> res = tracks.stream()
                .filter(t -> t.getArtist().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        res.forEach(System.out::println);
        if (res.isEmpty()) System.out.println("Не найдено.");
    }

    public void filterByType(String type) {
        tracks.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .forEach(System.out::println);
    }

    public void filterByDuration(int min, int max) {
        tracks.stream()
                .filter(t -> t.getDuration() >= min && t.getDuration() <= max)
                .forEach(System.out::println);
    }

    public void combinedFilter(String type, int min, int max, String artist) {
        tracks.stream()
                .filter(t -> type.isEmpty()   || t.getType().equalsIgnoreCase(type))
                .filter(t -> t.getDuration() >= min && t.getDuration() <= max)
                .filter(t -> artist.isEmpty() || t.getArtist().toLowerCase().contains(artist.toLowerCase()))
                .forEach(System.out::println);
    }

    public void sortByTitle(boolean asc) {
        Comparator<Track> cmp = Comparator.comparing(Track::getTitle);
        tracks.sort(asc ? cmp : cmp.reversed());
        printAll();
    }

    public void sortByArtist(boolean asc) {
        Comparator<Track> cmp = Comparator.comparing(Track::getArtist);
        tracks.sort(asc ? cmp : cmp.reversed());
        printAll();
    }

    public void sortByDuration(boolean asc) {
        Comparator<Track> cmp = Comparator.comparingInt(Track::getDuration);
        tracks.sort(asc ? cmp : cmp.reversed());
        printAll();
    }

    public void statistics() {
        if (tracks.isEmpty()) { System.out.println("Коллекция пуста."); return; }

        Map<String, Long> byType = tracks.stream()
                .collect(Collectors.groupingBy(Track::getType, Collectors.counting()));
        byType.forEach((k, v) -> System.out.println(k + ": " + v));

        DoubleSummaryStatistics stats = tracks.stream()
                .mapToDouble(Track::getDuration)
                .summaryStatistics();
        System.out.printf("Средняя длительность: %.1f сек%n", stats.getAverage());
        System.out.println("Мин: " + (int) stats.getMin() + " сек, Макс: " + (int) stats.getMax() + " сек");
        System.out.println("Всего: " + stats.getCount());
    }

    public void topNByDuration(int n) {
        tracks.stream()
                .sorted(Comparator.comparingInt(Track::getDuration).reversed())
                .limit(n)
                .forEach(System.out::println);
    }

    public void topNArtists(int n) {
        tracks.stream()
                .collect(Collectors.groupingBy(Track::getArtist, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(n)
                .forEach(e -> System.out.println(e.getKey() + " — " + e.getValue() + " треков"));
    }

    public void printGenres() {
        genres.forEach((genre, list) ->
                System.out.println(genre + " (" + list.size() + "): " +
                        list.stream().map(Track::getTitle).collect(Collectors.joining(", "))));
    }

    public void printJournal() {
        if (journal.isEmpty()) { System.out.println("Журнал пуст."); return; }
        new ArrayList<>(journal).forEach(System.out::println);
    }

    public void playAll() {
        tracks.forEach(Track::play);
    }

    public void downloadAll() {
        tracks.stream()
                .filter(t -> t instanceof Downloadable)
                .map(t -> (Downloadable) t)
                .forEach(Downloadable::download);
    }

    public void saveCsv() {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(CSV_FILE), "UTF-8"))) {
            pw.println("type,title,artist,duration,extra");
            for (Track t : tracks) {
                String extra = "";
                if (t instanceof Song s)    extra = s.getGenre();
                if (t instanceof Album a)   extra = a.getGenre() + "|" + a.getTrackCount();
                if (t instanceof Podcast p) extra = p.getHost() + "|" + p.getGenre();
                pw.printf("%s,%s,%s,%d,%s%n",
                        t.getType(), t.getTitle(), t.getArtist(), t.getDuration(), extra);
            }
            log("Экспорт CSV: " + CSV_FILE);
            System.out.println("Сохранено в " + CSV_FILE);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void loadCsv() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(CSV_FILE), "UTF-8"))) {
            br.readLine();
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", 5);
                if (p.length < 4) continue;
                String type = p[0], title = p[1], artist = p[2];
                int dur = Integer.parseInt(p[3]);
                String extra = p.length == 5 ? p[4] : "";
                Track t = switch (type) {
                    case "Song"    -> new Song(title, artist, dur, extra);
                    case "Album"   -> {
                        String[] ep = extra.split("\\|");
                        yield new Album(title, artist, dur,
                                ep.length > 0 ? ep[0] : "",
                                ep.length > 1 ? Integer.parseInt(ep[1]) : 0);
                    }
                    case "Podcast" -> {
                        String[] ep = extra.split("\\|");
                        yield new Podcast(title, artist, dur,
                                ep.length > 0 ? ep[0] : "",
                                ep.length > 1 ? ep[1] : "");
                    }
                    default -> null;
                };
                if (t != null) { tracks.add(t); count++; }
            }
            log("Импорт CSV: " + count + " записей");
            System.out.println("Загружено: " + count);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден.");
        } catch (IOException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
        }
    }
}