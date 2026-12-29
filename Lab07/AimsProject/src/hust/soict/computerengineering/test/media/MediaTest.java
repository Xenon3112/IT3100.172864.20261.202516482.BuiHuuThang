package hust.soict.computerengineering.test.media;

import hust.soict.computerengineering.aims.media.Book;

public class MediaTest {
    public static void main(String[] args) {

        Book a = new Book(1, "Java", "IT", 20f);
        Book b = new Book(2, "Java", "IT", 20f);
        Book c = new Book(3, "Java", "IT", 30f);

        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
        System.out.println(a.compareTo(b));
        System.out.println(a.compareTo(c));
        System.out.println(a.equals(null));
        System.out.println(a.equals("Hello"));
    }
}