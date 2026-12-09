import java.sql.SQLOutput;
import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;

            }

        }
        return null;
    }

    public void issueBook(String title) {
        Book book = searchBook(title);
        if (book == null) {
            System.out.println("Book not found");
        } else if (!book.isAvailable()) {
            System.out.println("Book is already issued");
        } else {
            book.setAvailable(false);
            System.out.println("Book issued: " + book.getTitle());
        }
    }
    public void returnBook(String title){
        Book book = searchBook(title);
        if(book == null){
            System.out.println("Book not found");
        } else if(book.isAvailable()){
            System.out.println("Book was not issued");
        } else {
            book.setAvailable(true);
            System.out.println("Book returned: " + book.getTitle());
        }
    }
    public void displayBooks(){
        for(Book book : books){
            System.out.println( book.getId() + " | " + book.getTitle() + " | " + book.getAuthor() + " | " + (book.isAvailable() ? "Available" : " Issued "));
        }

    }
    }
