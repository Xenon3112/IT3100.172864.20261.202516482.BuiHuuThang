package hust.soict.computerengineering.aims.media;

import java.util.ArrayList;

public class Book extends Media {
    private ArrayList<String> authors = new ArrayList<String>();
    public Book() {
        super();
    }
    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }
    public void addAuthor(String authorName) {
        if (authorName != null && !authors.contains(authorName)) {
            authors.add(authorName);
        }
    }
    public void removeAuthor(String authorName) {
        if (!authors.remove(authorName)) {
            throw new IllegalArgumentException(
                    "Author not found: " + authorName);
        }
    }
    @Override
    public String toString() {
        return "Book: " + super.toString()
                + ", Authors: " + authors;
    }
}
