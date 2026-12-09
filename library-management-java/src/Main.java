public class Main {
    public static void main() {
        Book b = new Book(1, "Clean Code", "Robert Martin");
        System.out.println(b.getTitle());
         Member m = new Member(1, " Pranjal");
        System.out.println(m.getName());

        Library library = new Library();
        library.addBook(b);
        library.addMember(m);
        System.out.println("Added successfully");


        Book found = library.searchBook("Xyz");
        if ( found != null) {
            System.out.println("Found: " + found.getTitle());
        } else {
            System.out.println("Book not found");
        }
        library.issueBook("clean code");
        library.issueBook("clean code");
        library.issueBook("xyz");

        library.returnBook("clean code");
        library.returnBook("clean code");
        library.returnBook("xyz");

        library.addBook(new Book(2, "effective java", "joshua bloch"));
        library.displayBooks();
        ;
    }
}
