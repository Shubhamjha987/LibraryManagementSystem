package JavaDev;


public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean availableStatus;

    //Default Constructor
    public Book() {
        this.title = "";
        this.author = "";
        this.isbn = "";
        this.publicationYear = 0;
        this.availableStatus = true;
    }

    //Parameterized Constructor
    public Book(String title, String author, String isbn, int publicationYear, boolean availableStatus) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.availableStatus = availableStatus;
    }


    //Getter and Setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title != null)
            this.title = title;
        else
            throw new IllegalArgumentException("Book title missing");
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if(author != null)
            this.author = author;
        else
            throw new IllegalArgumentException("The author of the book is mising.");
    }

    public String getIsbn() {
        return isbn;
    }



    public void setIsbn(String isbn) {
        if(isbn != null )
            this.isbn = isbn;
        else 
            throw new IllegalArgumentException("ISBN already exists");
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        if(publicationYear != 0)
            this.publicationYear = publicationYear;
        else 
            throw new IllegalArgumentException("Publication year is missing");
    }

    public boolean getAvailableStatus() {
        return availableStatus;
    }

    public void setAvailableStatus(boolean availableStatus) {
        this.availableStatus = availableStatus;
    }


    // toString() function
    @Override
    public String toString() {
        return "Title of the book is: " + title + "\nAuthor of the book is: " 
            + author + "\nISBN is: " + isbn + "\nPublication year: " 
            + publicationYear + "\nIs book available? :" + availableStatus;
    }


    // equalto() function
    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;

        if(obj == null && getClass() != obj.getClass()) return false;

        Book book = (Book) obj;

        return isbn != null && isbn.equals(book.isbn);
        
    }
}


