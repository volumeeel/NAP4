public class Song extends Track implements Downloadable {
    private String genre;

    public Song(String title, String artist, int duration, String genre) {
        super(title, artist, duration);
        this.genre = genre;
    }

    @Override public String getType()  { return "Song"; }
    @Override public String getGenre() { return genre;  }
    public void setGenre(String genre) { this.genre = genre; }

    @Override public void play()     { System.out.println("Воспроизведение песни: " + getTitle());  }
    @Override public void download() { System.out.println("Скачивание песни: " + getTitle());       }

    @Override
    public String toString() { return super.toString() + ", жанр: " + genre; }
}