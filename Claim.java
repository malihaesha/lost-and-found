import java.io.Serializable;

public class Claim implements Serializable {
    private int claimId;
    private int studentId;
    private int itemId;
    private Date claimDate;

    public Claim(int claimId, int studentId, int itemId,
                 Date claimDate) {
        this.claimId = claimId;
        this.studentId = studentId;
        this.itemId = itemId;
        this.claimDate = claimDate;
    }

    public int getClaimId() { return claimId; }
    public int getStudentId() { return studentId; }
    public int getItemId() { return itemId; }
    public Date getClaimDate() { return claimDate; }
}