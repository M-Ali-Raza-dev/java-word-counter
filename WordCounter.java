import java.io.*;
import java.nio.file.*;

public class WordCounter {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) { System.out.println("Usage: java WordCounter <file>"); return; }
        String text = new String(Files.readAllBytes(Paths.get(args[0])));
        long lines = text.lines().count();
        long words = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;
        long chars = text.length();
        System.out.println("Lines: " + lines);
        System.out.println("Words: " + words);
        System.out.println("Chars: " + chars);
    }
}