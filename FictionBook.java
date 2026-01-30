package JavaDev;

public class FictionBook extends Book {
    
    private String genre;
    private boolean isBestSeller;

    
    public FictionBook(String title, String author, String isbn, int publicationYear, boolean availableStatus, String genre, boolean isBestSeller) {
        super(title,author,isbn,publicationYear,availableStatus);
        this.genre = genre;
        this.isBestSeller = isBestSeller;
    }

    // over riding toString
    @Override
    public String toString() {
        return  super.toString()
                + "\nThe genre of the book is: " + genre
                + "\nIs the book best seller: " + isBestSeller;
    }


    //getter and setter
    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre){
        if(genre != null) {
            this.genre = genre;
        }else{
            throw new IllegalArgumentException("Genre is Missing");
        }
    }
}
