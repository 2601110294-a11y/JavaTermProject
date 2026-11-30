package JavaTermProject.domain;

import java.sql.Date;

public class Reservation {

    private int reservationId;
    private String memberId;
    private int classId;
    private Date reservationDate;
    private String reservationStatus;

    public Reservation() {
    }

    public Reservation(int reservationId, String memberId,
                       int classId, Date reservationDate,
                       String reservationStatus) {

        this.reservationId = reservationId;
        this.memberId = memberId;
        this.classId = classId;
        this.reservationDate = reservationDate;
        this.reservationStatus = reservationStatus;
    }

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public Date getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(Date reservationDate) {
        this.reservationDate = reservationDate;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }
}