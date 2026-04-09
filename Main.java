import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();
                lib.addBook(new Book(title, author));

            } else if (choice == 2) {
                lib.showBooks();

            } else if (choice == 3) {
                lib.showBooks();
                System.out.print("Enter number: ");
                int num = sc.nextInt();
                Book b = lib.getBook(num - 1);
                if (b != null) b.borrow();

            } else if (choice == 4) {
                lib.showBooks();
                System.out.print("Enter number: ");
                int num = sc.nextInt();
                Book b = lib.getBook(num - 1);
                if (b != null) b.returnBook();

            } else if (choice == 5) {
                System.out.print("Enter title or author keyword: ");
                String keyword = sc.nextLine();
                lib.search(keyword);
            } else if (choice == 6) {
                break;
            }
        }
    }
}