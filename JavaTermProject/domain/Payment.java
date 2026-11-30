package JavaTermProject.domain;

import java.sql.Date;

public class Payment {

    private int paymentId;
    private String memberId;
    private int membershipId;
    private int amount;
    private Date paymentDate;

    public Payment() {
    }

    public Payment(int paymentId, String memberId,
                   int membershipId, int amount,
                   Date paymentDate) {

        this.paymentId = paymentId;
        this.memberId = memberId;
        this.membershipId = membershipId;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(int membershipId) {
        this.membershipId = membershipId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
}