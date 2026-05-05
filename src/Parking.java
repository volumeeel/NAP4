public class Parking {
    private String[] spots;
    private int size;

    public Parking(int size) {
        this.size   = size;
        this.spots  = new String[size];
    }

    public boolean arrive(int preferredSpot, String carPlate) {
        if (preferredSpot < 0 || preferredSpot >= size) {
            System.out.println("Неверное место.");
            return false;
        }
        for (int i = preferredSpot; i < size; i++) {
            if (spots[i] == null) {
                spots[i] = carPlate;
                System.out.println("Машина " + carPlate + " припаркована на месте " + i);
                return true;
            }
        }
        System.out.println("Нет свободных мест правее " + preferredSpot);
        return false;
    }

    public boolean leave(String carPlate) {
        for (int i = 0; i < size; i++) {
            if (carPlate.equals(spots[i])) {
                spots[i] = null;
                System.out.println("Машина " + carPlate + " уехала с места " + i);
                return true;
            }
        }
        System.out.println("Машина " + carPlate + " не найдена.");
        return false;
    }

    public void printStatus() {
        System.out.println("Стоянка (" + size + " мест):");
        for (int i = 0; i < size; i++) {
            System.out.println("  [" + i + "] " + (spots[i] == null ? "свободно" : spots[i]));
        }
    }
}