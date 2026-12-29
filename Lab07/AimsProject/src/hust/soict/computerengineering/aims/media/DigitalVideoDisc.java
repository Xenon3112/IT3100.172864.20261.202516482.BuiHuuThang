package hust.soict.computerengineering.aims.media;

import hust.soict.computerengineering.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDiscs = 0;
    private static int nextId() {
        return ++nbDigitalVideoDiscs;
    }
    public DigitalVideoDisc(String title) {
        this(title, null, null, 0, 0);
    }
    public DigitalVideoDisc(String title, String category, float cost) {
        this(title, category, null, 0, cost);
    }
    public DigitalVideoDisc(String title, String category,
                            String director, float cost) {
        this(title, category, director, 0, cost);
    }
    public DigitalVideoDisc(String title, String category, String director,
                            int length, float cost) {
        super(nextId(), title, category, cost, length, director);
    }
    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: DVD length is non-positive: "
                    + getTitle();

            System.err.println(message);
            throw new PlayerException(message);
        }

        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }
    @Override
    public String toString() {
        return "DVD: " + super.toString()
                + ", Director: " + getDirector()
                + ", Length: " + getLength();
    }
}
