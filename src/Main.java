import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibrarySystem lib = new LibrarySystem();

        while (true) {
            System.out.println("\n====== 📚 LIBRARY MENU ======");
            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter book name: ");
                    lib.addBook(sc.nextLine());
                    break;

                case 2:
                    lib.showBooks();
                    break;

                case 3:
                    System.out.print("Enter book name: ");
                    lib.issueBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter book name: ");
                    String name = sc.nextLine();
                    System.out.print("Days late: ");
                    int days = sc.nextInt();
                    lib.returnBook(name, days);
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}