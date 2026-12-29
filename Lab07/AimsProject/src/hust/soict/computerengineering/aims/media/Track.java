package hust.soict.computerengineering.aims.media;

import java.util.Objects;

import hust.soict.computerengineering.aims.exception.PlayerException;

public class Track implements Playable {
    private String title;
    private int length;
    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
    public String getTitle() {
        return title;
    }
    public int getLength() {
        return length;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Track)) {
            return false;
        }
        Track other = (Track) obj;
        return length == other.length
                && Objects.equals(title, other.title);
    }
    @Override
    public int hashCode() {
        return Objects.hash(title, length);
    }
    @Override
    public String toString() {
        return "Track: " + title + ", Length: " + length;
    }
    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: Track length is non-positive: "
                    + getTitle();

            System.err.println(message);
            throw new PlayerException(message);
        }

        System.out.println("Playing Track: " + getTitle());
        System.out.println("Track length: " + getLength());
    }
}
