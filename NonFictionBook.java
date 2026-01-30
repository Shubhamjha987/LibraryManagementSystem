package JavaDev;

public class NonFictionBook extends Book{
    private String subjectArea;
    private String edition;

    
    public NonFictionBook(String title, String author, String isbn, int publicationYear, boolean availableStatus, String subjectArea, String edition) {
        super(title,author,isbn,publicationYear,availableStatus);
        this.subjectArea = subjectArea;
        this.edition = edition;
    }

    // over riding toString
    @Override
    public String toString() {
        return  super.toString()
                + "\nThe subject of the book is: " + subjectArea
                + "\nThe edition of the book is " + edition;
    }


    //getter and setter
    public String getSubjectArea() {
        return subjectArea;
    }

    public void setSubjectArea(String subjectArea){
        if(subjectArea != null) {
            this.subjectArea = subjectArea;
        }else{
            throw new IllegalArgumentException("Subject Area is Missing");
        }
    }
}
