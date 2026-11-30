package JavaTermProject.domain;

public class Member {
    private String memberId;
    private String password;
    private String name;
    private int age;
    private String phone;

    public Member() {
    }

    public Member(String memberId, String password,
                  String name, int age, String phone) {
        this.memberId = memberId;
        this.password = password;
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}