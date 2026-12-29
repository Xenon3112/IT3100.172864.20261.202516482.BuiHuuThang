package hust.soict.computerengineering.test.cart;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.exception.LimitExceededException;

public class CartTest {
    public static void main(String[] args) throws LimitExceededException {
        Cart cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladdin", "Animation", 18.99f);
        DigitalVideoDisc dvd4 = new DigitalVideoDisc(
                "The Avengers", "Action", 25.00f);
        cart.addMedia(dvd1);
        cart.addMedia(dvd2);
        cart.addMedia(dvd3);
        cart.addMedia(dvd4);
        System.out.println("========== ORIGINAL CART ==========");
        cart.print();
        System.out.println("\n========== SORT BY TITLE AND COST ==========");
        cart.sortByTitleCost();
        cart.print();
        System.out.println("\n========== SORT BY COST AND TITLE ==========");
        cart.sortByCostTitle();
        cart.print();
    }
}
