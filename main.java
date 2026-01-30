package JavaDev;

import java.time.LocalDate;

public class main {
    public static void main(String[] args) {

        Book book1 = new Book("abcd", "shubham", "wxy234", 2020, true);
        Book book2 = new Book("abcdef", "shubham", "wxy234rr", 2022, true);
        Book book3 = new Book("abcdefgh", "shubham", "wxy234aa", 2024, true);
        Book book4 = new Book("abcdffdrg", "shubham", "wxy234gg", 2020, true);


        Member mem1 = new Member(
            1,
            "Utkarsha",
            "akhboks@gmail.com",
            LocalDate.of(2024, 1, 10)
        );

        Member mem2 = new Member(
            2,
            "shubahm",
            "aboks@gmail.com",
            LocalDate.of(2024, 1, 11)
        );

        Member mem3 = new Member(
            3,
            "dfujdu",
            "akhbs@gmail.com",
            LocalDate.of(2024, 1, 12)
        );

        Member mem4 = new Member(
            4,
            "Shitun",
            "efefe@gmail.com",
            LocalDate.of(2024, 1, 13)
        );

        Member mem5 = new Member(
            5,
            "Utk",
            "akhnknroks@gmail.com",
            LocalDate.of(2024, 1, 14)
        );

        Library lib1 = new Library();
        lib1.addBook(book1);
        lib1.addBook(book2);
        lib1.addBook(book3);
        lib1.addBook(book4);

        lib1.registerMember(mem1);
        lib1.registerMember(mem2);
        lib1.registerMember(mem3);
        lib1.registerMember(mem4);
        lib1.registerMember(mem5);

        lib1.borrowBook("wxy234rr", 1);
        lib1.borrowBook("wxy234", 2);
        lib1.borrowBook("wxy234aa", 1);
        lib1.borrowBook("wxy234gg", 3);

        lib1.removeBook("wxy234gg");
        lib1.removeBook("wxy234");

        if(lib1.searchBooksByTitle("abcd")) System.out.println("the book is found");
        else System.out.println("the book doesnot exist");

        if(lib1.searchBooksByAuthor("shubham"))System.out.println("the book is found");
        else System.out.println("the book doesnot exist");

        lib1.displayAllBooks();
        lib1.displayAllMembers();

        lib1.removeBook("wxy234aa");
        lib1.unregisterMember(2);
    }
}
