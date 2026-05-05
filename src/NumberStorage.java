import java.util.TreeSet;

public class NumberStorage {
    private TreeSet<Integer> set = new TreeSet<>();

    public void add(int n) {
        set.add(n);
        System.out.println("Добавлено: " + n);
    }

    public void remove(int n) {
        if (set.remove(n)) System.out.println("Удалено: " + n);
        else System.out.println("Число не найдено.");
    }

    public void findClosest(int target) {
        if (set.isEmpty()) { System.out.println("Хранилище пусто."); return; }
        Integer lower  = set.floor(target);
        Integer higher = set.ceiling(target);
        int result;
        if      (lower == null)  result = higher;
        else if (higher == null) result = lower;
        else result = (Math.abs(target - lower) <= Math.abs(target - higher)) ? lower : higher;
        System.out.println("Ближайшее к " + target + ": " + result);
    }

    public void printAll() {
        System.out.println("Хранилище: " + set);
    }
}