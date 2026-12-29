package hust.soict.computerengineering.aims.media;

import java.util.Objects;
import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;
    public static final Comparator<Media> COMPARE_BY_TITLE_COST =
            new MediaComparatorByTitleCost();

    public static final Comparator<Media> COMPARE_BY_COST_TITLE =
            new MediaComparatorByCostTitle();
    public Media() {
        super();
    }
    public Media(int id, String title, String category, float cost) {
        if (!Float.isFinite(cost) || cost < 0) {
            throw new IllegalArgumentException(
                    "Cost must be a finite, non-negative number.");
        }

        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getCategory() {
        return category;
    }
    public float getCost() {
        return cost;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Media other)) {
            return false;
        }

        return Objects.equals(title, other.title)
                && Float.compare(cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    @Override
    public int compareTo(Media other) {
        Objects.requireNonNull(other, "Media cannot be null");

        Comparator<String> byTitle =
                Comparator.nullsFirst(String::compareTo);

        int result = byTitle.compare(title, other.title);

        if (result != 0) {
            return result;
        }

        return Float.compare(other.cost, cost);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Title: " + title
                + ", Category: " + category
                + ", Cost: " + cost;
    }
}
