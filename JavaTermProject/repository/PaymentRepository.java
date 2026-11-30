package JavaTermProject.repository;

import JavaTermProject.domain.Payment;

import java.sql.*;
import java.util.ArrayList;

public class PaymentRepository {

    // 결제 조회
    public ArrayList<Payment> select() {

        ArrayList<Payment> paymentList = new ArrayList<>();

        String sql = "SELECT * FROM payment ORDER BY payment_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Payment payment = new Payment();

                payment.setPaymentId(
                        rs.getInt("payment_id"));

                payment.setMemberId(
                        rs.getString("member_id"));

                payment.setMembershipId(
                        rs.getInt("membership_id"));

                payment.setAmount(
                        rs.getInt("amount"));

                payment.setPaymentDate(
                        rs.getDate("payment_date"));

                paymentList.add(payment);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return paymentList;
    }

    // 결제 등록
    public int insert(Payment payment) {

        int result = 0;

        String sql = "INSERT INTO payment " +
                "(payment_id, member_id, membership_id, " +
                "amount, payment_date) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, payment.getPaymentId());
            pstmt.setString(2, payment.getMemberId());
            pstmt.setInt(3, payment.getMembershipId());
            pstmt.setInt(4, payment.getAmount());
            pstmt.setDate(5, payment.getPaymentDate());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 결제 수정
    public int update(Payment payment) {

        int result = 0;

        String sql = "UPDATE payment SET member_id = ?, " +
                "membership_id = ?, amount = ?, " +
                "payment_date = ? WHERE payment_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, payment.getMemberId());
            pstmt.setInt(2, payment.getMembershipId());
            pstmt.setInt(3, payment.getAmount());
            pstmt.setDate(4, payment.getPaymentDate());
            pstmt.setInt(5, payment.getPaymentId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 결제 삭제
    public int delete(int paymentId) {

        int result = 0;

        String sql = "DELETE FROM payment WHERE payment_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, paymentId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}