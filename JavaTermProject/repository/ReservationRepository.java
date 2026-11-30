package JavaTermProject.repository;

import JavaTermProject.domain.Reservation;

import java.sql.*;
import java.util.ArrayList;

public class ReservationRepository {

    // 예약 조회
    public ArrayList<Reservation> select() {

        ArrayList<Reservation> reservationList = new ArrayList<>();

        String sql = "SELECT * FROM reservation ORDER BY reservation_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Reservation reservation = new Reservation();

                reservation.setReservationId(
                        rs.getInt("reservation_id"));

                reservation.setMemberId(
                        rs.getString("member_id"));

                reservation.setClassId(
                        rs.getInt("class_id"));

                reservation.setReservationDate(
                        rs.getDate("reservation_date"));

                reservation.setReservationStatus(
                        rs.getString("reservation_status"));

                reservationList.add(reservation);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reservationList;
    }

    // 예약 등록
    public int insert(Reservation reservation) {

        int result = 0;

        String sql = "INSERT INTO reservation " +
                "(reservation_id, member_id, class_id, " +
                "reservation_date, reservation_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, reservation.getReservationId());
            pstmt.setString(2, reservation.getMemberId());
            pstmt.setInt(3, reservation.getClassId());
            pstmt.setDate(4, reservation.getReservationDate());
            pstmt.setString(5, reservation.getReservationStatus());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 예약 수정
    public int update(Reservation reservation) {

        int result = 0;

        String sql = "UPDATE reservation SET member_id = ?, " +
                "class_id = ?, reservation_date = ?, " +
                "reservation_status = ? WHERE reservation_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, reservation.getMemberId());
            pstmt.setInt(2, reservation.getClassId());
            pstmt.setDate(3, reservation.getReservationDate());
            pstmt.setString(4, reservation.getReservationStatus());
            pstmt.setInt(5, reservation.getReservationId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 예약 삭제
    public int delete(int reservationId) {

        int result = 0;

        String sql = "DELETE FROM reservation WHERE reservation_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, reservationId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}