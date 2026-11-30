package JavaTermProject.domain;

public class Trainer {

    private int trainerId;
    private String name;
    private String phone;
    private String specialty;

    public Trainer() {
    }

    public Trainer(int trainerId, String name,
                   String phone, String specialty) {
        this.trainerId = trainerId;
        this.name = name;
        this.phone = phone;
        this.specialty = specialty;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}