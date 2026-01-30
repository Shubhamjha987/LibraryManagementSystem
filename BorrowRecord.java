package JavaDev;

import java.time.LocalDate;

public class BorrowRecord {
    private String isbn;
    private int memberId;
    private LocalDate borrowDate;
    private boolean isReturned;


    public BorrowRecord(String isbn, int memberId) {
        this.isbn = isbn;
        this.memberId = memberId;
        this.borrowDate = LocalDate.now();
        this.isReturned = false;
    }
    
    public String getIsbn(){
        return isbn;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public boolean getIsReturned() {
        return isReturned;
    }
}
