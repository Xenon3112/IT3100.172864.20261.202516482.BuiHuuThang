package hust.soict.computerengineering.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class GarbageCreator {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(
                Paths.get("test.txt"), StandardCharsets.UTF_8);
        long start = System.currentTimeMillis();
        String output = "";
        for (int i = 0; i < content.length(); i++) {
            output += content.charAt(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("Thoi gian: " + (end - start) + " ms");
        System.out.println("Do dai chuoi: " + output.length());
    }
}