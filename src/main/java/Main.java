import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

public class Main {
  public static void main(String[] args) {

    ArrayList<HashSet<String>> zbiory = new ArrayList<>();
    HashSet zbiór;
    Scanner scanner = new Scanner(System.in);

    scanner.useDelimiter(System.getProperty("line.separator"));
    String regular_sequence = "\\{.*\\}";

    try {
      BufferedReader reader = new BufferedReader(new FileReader("file.txt"));
      String line;

      while ((line = reader.readLine()) != null) {
        if (line.matches(regular_sequence)) {
          System.out.println(line);
          zbiór = new HashSet<>();
          // line = line.substring(1, line.length() - 1);
          line = line.replaceAll("[{}]", "");
          Scanner scanner_line = new Scanner(line);
          scanner_line.useDelimiter(",");

          while (scanner_line.hasNext()) {
            zbiór.add(scanner_line.next());
            System.out.println(zbiór);
          }
          scanner_line.close();
          zbiory.add(zbiór);
        }
      }
      scanner.close();
      reader.close();

    } catch (IOException e) {
      System.out.println(e.getMessage());
    }

    System.out.println("---------------");

    for (HashSet<String> sets : zbiory) {
      System.out.print("{");
      Iterator<String> iterator = sets.iterator();
      while (iterator.hasNext()) {
        System.out.print(iterator.next());

        if (iterator.hasNext()) {
          System.out.print(", ");
        }
      }
      System.out.print("}");
      System.out.println();
    }

  }
}