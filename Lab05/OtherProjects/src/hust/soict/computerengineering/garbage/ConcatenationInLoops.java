package hust.soict.computerengineering.garbage;

import java.util.Random;

public class ConcatenationInLoops {
    public static void main(String[] args) {
        Random r = new Random(123);
        long start;
        String s = "";
        start = System.currentTimeMillis();
        for (int i = 0; i < 65536; i++) {
            s += r.nextInt(2);
        }
        System.out.println("String +: "
                + (System.currentTimeMillis() - start) + " ms");
        r = new Random(123);
        StringBuffer sbf = new StringBuffer();
        start = System.currentTimeMillis();
        for (int i = 0; i < 65536; i++) {
            sbf.append(r.nextInt(2));
        }
        System.out.println("StringBuffer: "
                + (System.currentTimeMillis() - start) + " ms");
        r = new Random(123);
        StringBuilder sbd = new StringBuilder();
        start = System.currentTimeMillis();
        for (int i = 0; i < 65536; i++) {
            sbd.append(r.nextInt(2));
        }
        System.out.println("StringBuilder: "
                + (System.currentTimeMillis() - start) + " ms");
    }
}