package JavaDev;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    /* private String libraryName;
 */
    //Add book Method
    public void addBook(Book book) {
        if(book != null) {
            books.add(book);
            System.out.println("the book is added " + book);
        }
    }
    // Remove book Method
    public void removeBook(String isbn) {
        Iterator<Book> iterator = books.iterator();

        while(iterator.hasNext()) {
            Book book = iterator.next();
            if(book.getIsbn() == isbn){
                iterator.remove();
                System.out.println("the book is removed");
            }
        }
    }

    //Registering  members
    public void registerMember(Member member) {
        if(member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        for(Member m : members) {
            if(m.getMemberId() == member.getMemberId()) {
                System.out.println("the member id already exist");
                return;
            }
        }

        members.add(member);
        System.out.println("Member added successfully: " + member);
    }
    

    //Un-Registering Member
    public void unregisterMember(int memberId) {
        Iterator<Member> iterator = members.iterator();

        while(iterator.hasNext()) {
            Member member = iterator.next();
            if(member.getMemberId() == memberId){
                iterator.remove();
                System.out.println("the member is removed");
            }
        }
    }

    //Borrow Book
    public void borrowBook(String isbn, int memberId) {
        Book book = findByIsbn(isbn);
        Member member = findMember(memberId);

        if(book == null || !book.getAvailableStatus()) {
            throw new IllegalArgumentException("Book not availabe");
        }

        if(member == null) {
            throw new IllegalArgumentException("Member not Found");
        }

        book.setAvailableStatus(false);
        borrowRecords.add(new BorrowRecord(isbn, memberId));
        if(book.getAvailableStatus() == false) {
            System.out.println("You have borrowed the book with isbn :" + isbn);
        }
    }

    private Book findByIsbn(String isbn) {

        for(Book b : books) {
            if(b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    private Member findMember(int memberId){
        for(Member m : members) {
            if(m.getMemberId() == memberId) return m;
        }
        return null;
    }


    // Return Book
    public void returnBook(String isbn, int memberId) {
        Book book = findByIsbn(isbn);
        Member member = findMember(memberId);
        BorrowRecord bookToReturn = null;

        if(book == null) {
            throw new IllegalArgumentException("Book not availabe");
        }

        if(member == null) {
            throw new IllegalArgumentException("Member not Found");
        }


        for(BorrowRecord record : borrowRecords) {
            if(record.getIsbn().equals(isbn) && record.getMemberId() == memberId){
                bookToReturn = record;
                break;
            }
        }
        
        borrowRecords.remove(bookToReturn);
        book.setAvailableStatus(true);
        if(book.getAvailableStatus() == true) {
            System.out.println("you have returned the book with isbn:" + isbn);
        }
    }

    // Search the book by title
    public boolean searchBooksByTitle(String title) {

        if(title == null) return false;

        for(Book book : books) {
            if(book.getTitle().equalsIgnoreCase(title)) return true;
        }
        return false;
    }

    // Search the book by author
    public boolean searchBooksByAuthor(String author) {

        if(author == null) return false;

        for(Book book : books) {
            if(book.getAuthor().equalsIgnoreCase(author)) return true;
        }

        return false;
    }

    // Display All books
    public void displayAllBooks() {

        for(Book book : books) {
            System.out.println(book);
        }
    }


    //DDisplay all members
    public void displayAllMembers() {

        for(Member member : members) {
            System.out.println(member);
        }
    }
}
