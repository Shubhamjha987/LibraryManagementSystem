package JavaDev;
import java.util.regex.Pattern;
import java.time.LocalDate;


public class Member {

    private int memberId;
    private String name;
    private String email;
    private LocalDate membershipDate;

    //Default Constructor
    public Member() {
        this.memberId = 0;
        this.name = "";
        this.email = "";
        this.membershipDate = LocalDate.now();
    }

    // Parameterized Constructor
    public Member(int memberId, String name, String email, LocalDate membershipDate) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.membershipDate = membershipDate;
    }

    //Getter and Setter
    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email){
        if(validateEmail(email))
        this.email = email;

        else{
            throw new IllegalArgumentException("Invalid email format.");
        }
    }

    public LocalDate getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(LocalDate membershipDate){
        this.membershipDate = membershipDate;
    }


    //To String
    @Override
    public String toString() {
        return "The member of the library is" + name + "his Id is " + memberId + "His email is " + email + "He joined the library on " + membershipDate;
    }

    // Email Validation
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private boolean validateEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
}
