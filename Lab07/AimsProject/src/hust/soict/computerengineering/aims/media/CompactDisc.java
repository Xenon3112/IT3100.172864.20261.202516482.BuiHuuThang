package hust.soict.computerengineering.aims.media;

import java.util.ArrayList;

import hust.soict.computerengineering.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();
    public CompactDisc() {
        super();
    }
    public CompactDisc(int id, String title, String category, float cost,
                       String director, String artist) {
        super(id, title, category, cost, 0, director);
        this.artist = artist;
    }
    public String getArtist() {
        return artist;
    }
    public void addTrack(Track track) {
        if (track == null) {
            return;
        }

        if (!tracks.contains(track)) {
            tracks.add(track);
        } else {
            System.out.println("Track already exists!");
        }
    }
    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
        } else {
            System.out.println("Track does not exist!");
        }
    }
    @Override
    public int getLength() {
        int total = 0;

        for (Track track : tracks) {
            total += track.getLength();
        }

        return total;
    }
    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: CD length is non-positive: "
                    + getTitle();

            System.err.println(message);
            throw new PlayerException(message);
        }

        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());

        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException e) {
                throw new PlayerException(
                        "CD " + getTitle() + " - " + e.getMessage(), e);
            }
        }
    }
    @Override
    public String toString() {
        String result = "CD: " + super.toString()
                + ", Artist: " + artist
                + ", Tracks: ";

        for (Track track : tracks) {
            result += "\n  " + track;
        }

        return result;
    }
}
