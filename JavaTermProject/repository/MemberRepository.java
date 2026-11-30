package JavaTermProject.repository;

import JavaTermProject.domain.Member;

import java.sql.*;
import java.util.ArrayList;

public class MemberRepository {

    public ArrayList<Member> select() {
        ArrayList<Member> memberList = new ArrayList<>();

        String sql = "SELECT * FROM member ORDER BY member_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Member member = new Member();

                member.setMemberId(rs.getString("member_id"));
                member.setPassword(rs.getString("password"));
                member.setName(rs.getString("name"));
                member.setAge(rs.getInt("age"));
                member.setPhone(rs.getString("phone"));

                memberList.add(member);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return memberList;
    }

    public int insert(Member member) {
        int result = 0;

        String sql = "INSERT INTO member " +
                "(member_id, password, name, age, phone) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, member.getMemberId());
            pstmt.setString(2, member.getPassword());
            pstmt.setString(3, member.getName());
            pstmt.setInt(4, member.getAge());
            pstmt.setString(5, member.getPhone());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public int update(Member member) {
        int result = 0;

        String sql = "UPDATE member SET password = ?, " +
                "name = ?, age = ?, phone = ? " +
                "WHERE member_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, member.getPassword());
            pstmt.setString(2, member.getName());
            pstmt.setInt(3, member.getAge());
            pstmt.setString(4, member.getPhone());
            pstmt.setString(5, member.getMemberId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public int delete(String memberId) {
        int result = 0;

        String sql = "DELETE FROM member WHERE member_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, memberId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}