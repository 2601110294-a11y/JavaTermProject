package JavaTermProject.repository;

import JavaTermProject.domain.Membership;

import java.sql.*;
import java.util.ArrayList;

public class MembershipRepository {

    // 이용권 조회
    public ArrayList<Membership> select() {

        ArrayList<Membership> membershipList = new ArrayList<>();

        String sql = "SELECT * FROM membership ORDER BY membership_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Membership membership = new Membership();

                membership.setMembershipId(
                        rs.getInt("membership_id"));

                membership.setMembershipType(
                        rs.getString("membership_type"));

                membership.setPrice(
                        rs.getInt("price"));

                membership.setDuration(
                        rs.getInt("duration"));

                membershipList.add(membership);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return membershipList;
    }

    // 이용권 등록
    public int insert(Membership membership) {

        int result = 0;

        String sql = "INSERT INTO membership " +
                "(membership_id, membership_type, price, duration) " +
                "VALUES (?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, membership.getMembershipId());
            pstmt.setString(2, membership.getMembershipType());
            pstmt.setInt(3, membership.getPrice());
            pstmt.setInt(4, membership.getDuration());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 이용권 수정
    public int update(Membership membership) {

        int result = 0;

        String sql = "UPDATE membership SET membership_type = ?, " +
                "price = ?, duration = ? WHERE membership_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, membership.getMembershipType());
            pstmt.setInt(2, membership.getPrice());
            pstmt.setInt(3, membership.getDuration());
            pstmt.setInt(4, membership.getMembershipId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 이용권 삭제
    public int delete(int membershipId) {

        int result = 0;

        String sql = "DELETE FROM membership WHERE membership_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, membershipId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}