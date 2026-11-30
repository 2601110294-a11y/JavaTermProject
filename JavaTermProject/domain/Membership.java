package JavaTermProject.domain;

public class Membership {

    private int membershipId;
    private String membershipType;
    private int price;
    private int duration;

    public Membership() {
    }

    public Membership(int membershipId, String membershipType,
                      int price, int duration) {

        this.membershipId = membershipId;
        this.membershipType = membershipType;
        this.price = price;
        this.duration = duration;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(int membershipId) {
        this.membershipId = membershipId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}