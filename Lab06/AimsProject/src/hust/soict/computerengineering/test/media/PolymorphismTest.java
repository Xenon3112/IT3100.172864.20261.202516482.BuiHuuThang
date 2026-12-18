package hust.soict.computerengineering.test.media;

import java.util.ArrayList;

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Track;

public class PolymorphismTest {
    public static void main(String[] args) {
        ArrayList<Media> mediaList = new ArrayList<Media>();
        Book book = new Book(1, "Java Programming", "Computer", 50.0f);
        book.addAuthor("Nguyen Van A");
        book.addAuthor("Tran Van B");
        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "Java Tutorial", "Education", "John", 120, 100.0f);
        CompactDisc cd = new CompactDisc(
                3, "Music Album", "Music", 80.0f, "Director A", "Artist A");
        cd.addTrack(new Track("Song 1", 180));
        cd.addTrack(new Track("Song 2", 200));
        mediaList.add(book);
        mediaList.add(dvd);
        mediaList.add(cd);
        for (Media media : mediaList) {
            System.out.println(media.toString());
            System.out.println("-------------------------");
        }
    }
}
