package hust.soict.computerengineering.test.media;

import hust.soict.computerengineering.aims.media.Book;

public class BookTest {
    public static void main(String[] args) {

        Book book = new Book(
                1, "Java Programming", "IT", 20.0f);

        book.addAuthor("Nguyen Van A");

        try {
            book.removeAuthor("Nguyen Van A");
            System.out.println("Remove successfully!");

            book.removeAuthor("Nguyen Van B");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program continues...");
    }
}