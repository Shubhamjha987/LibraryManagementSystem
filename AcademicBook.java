package JavaDev;

public class AcademicBook extends NonFictionBook {
    private String isbn10;
    private String publisher;

    public AcademicBook(String title, String author, String isbn, int publicationYear, boolean availableStatus, String subjectArea, String edition, String isbn10, String publisher) {
        super(title, author, isbn10, publicationYear, availableStatus, subjectArea, edition);
        this.isbn10 = isbn10;
        this.publisher = publisher;
    }

    @Override
    public String toString() {
        return super.toString() 
        + "the isbn10 of the book is: " + isbn10
        + "the name of publisher is: " + publisher;
    }
}
