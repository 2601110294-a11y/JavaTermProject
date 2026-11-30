package JavaTermProject.domain;

import java.sql.Timestamp;

public class GymClass {

    private int classId;
    private String className;
    private Timestamp classDatetime;
    private int trainerId;

    public GymClass() {
    }

    public GymClass(int classId, String className,
                    Timestamp classDatetime, int trainerId) {
        this.classId = classId;
        this.className = className;
        this.classDatetime = classDatetime;
        this.trainerId = trainerId;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Timestamp getClassDatetime() {
        return classDatetime;
    }

    public void setClassDatetime(Timestamp classDatetime) {
        this.classDatetime = classDatetime;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }
}