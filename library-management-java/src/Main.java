import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n---- Library Menu ---");
            System.out.println("1. Add book");
            System.out.println("2. Show all the books");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("0. Exit");
            System.out.println("Enter choice");
            choice = sc.nextInt();
            sc.nextLine();
            if ( choice == 1){
                System.out.println("Book id: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Title: ");
            String title = sc.nextLine();
            System.out.println("Author: ");
            String author = sc.nextLine();
            library.addBook(new Book(id, title, author));
            System.out.println("Book added");
        } else if ( choice == 2) {
                library.displayBooks();
            } else if (choice == 3) {
                System.out.println("Title to issue: ");
                String title = sc.nextLine();
                library.issueBook(title);
            } else if (choice == 4) {
                System.out.print("Title to Return: ");
                String title = sc.nextLine();
                library.returnBook(title);

            }

        }
        System.out.println("goodbye!");
    }

}























//public class Main {
//    public static void main() {
//        Book b = new Book(1, "Clean Code", "Robert Martin");
//        System.out.println(b.getTitle());
//         Member m = new Member(1, " Pranjal");
//        System.out.println(m.getName());
//
//        Library library = new Library();
//        library.addBook(b);
//        library.addMember(m);
//        System.out.println("Added successfully");
//
//
//        Book found = library.searchBook("Xyz");
//        if ( found != null) {
//            System.out.println("Found: " + found.getTitle());
//        } else {
//            System.out.println("Book not found");
//        }
//        library.issueBook("clean code");
//        library.issueBook("clean code");
//        library.issueBook("xyz");
//
//        library.returnBook("clean code");
//        library.returnBook("clean code");
//        library.returnBook("xyz");
//
//        library.addBook(new Book(2, "effective java", "joshua bloch"));
//        library.displayBooks();
//        ;
//    }
//}
