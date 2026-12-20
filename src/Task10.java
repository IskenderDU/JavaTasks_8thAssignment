import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;
}

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split("\\s+");

            Book b = new Book();
            b.year = Integer.parseInt(parts[parts.length - 1]);
            b.author = parts[parts.length - 2];

            String title = parts[0];
            for (int j = 1; j < parts.length - 2; j++) {
                title += " " + parts[j];
            }
            b.title = title;
            books[i] = b;
        }

        for (int i = 0; i < n; i++) {
            if (books[i].year > 2000) {
                System.out.println(books[i].title + " " + books[i].author + " " + books[i].year);
            }
        }
    }
}