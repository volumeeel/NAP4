public class Podcast extends Track {
    private String host;
    private String topic;

    public Podcast(String title, String artist, int duration, String host, String topic) {
        super(title, artist, duration);
        this.host  = host;
        this.topic = topic;
    }

    @Override public String getType()  { return "Podcast"; }
    @Override public String getGenre() { return topic;     }
    public String getHost()            { return host;  }
    public void setHost(String host)   { this.host = host; }
    public void setTopic(String topic) { this.topic = topic; }

    @Override public void play() { System.out.println("Воспроизведение подкаста: " + getTitle()); }

    @Override
    public String toString() { return super.toString() + ", ведущий: " + host + ", тема: " + topic; }
}