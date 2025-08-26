package Task3;

class Media {
    String title;
    int duration;

    public Media(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public void play() {
        System.out.println("Playing media");
    }
}

class Music extends Media {
    String artist;

    public Music(String title, int duration, String artist) {
        super(title, duration);
        this.artist = artist;
    }

    public void play() {
        System.out.println("Playing music " + artist + ": " + title);
    }
}

class Video extends Media {
    String resolution;

    public Video(String title, int duration, String resolution) {
        super(title, duration);
        this.resolution = resolution;
        this.resolution = resolution;
    }

    public void play() {
        System.out.println("Playing video " + title + " at resolution " + resolution);
    }
}

public class Program2 {
    public static void main(String[] args) {
        Media media1 = new Music("Shape of You", 4, "Ed Sheeran");
        Media media2 = new Video("Nature Documentary", 50, "1920x1080");

        media1.play();
        media2.play();
    }
}