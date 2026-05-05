public class Album extends Track implements Downloadable {
    private String genre;
    private int    trackCount;

    public Album(String title, String artist, int duration, String genre, int trackCount) {
        super(title, artist, duration);
        this.genre      = genre;
        this.trackCount = trackCount;
    }

    @Override public String getType()  { return "Album"; }
    @Override public String getGenre() { return genre;   }
    public int  getTrackCount()        { return trackCount; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setTrackCount(int n)   { this.trackCount = n; }

    @Override public void play()     { System.out.println("Воспроизведение альбома: " + getTitle()); }
    @Override public void download() { System.out.println("Скачивание альбома: " + getTitle());      }

    @Override
    public String toString() { return super.toString() + ", жанр: " + genre + ", треков: " + trackCount; }
}