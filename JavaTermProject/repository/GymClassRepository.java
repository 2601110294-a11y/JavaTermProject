package JavaTermProject.repository;

import JavaTermProject.domain.GymClass;

import java.sql.*;
import java.util.ArrayList;

public class GymClassRepository {

    // 운동 수업 조회
    public ArrayList<GymClass> select() {

        ArrayList<GymClass> classList = new ArrayList<>();

        String sql = "SELECT * FROM gym_class ORDER BY class_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                GymClass gymClass = new GymClass();

                gymClass.setClassId(rs.getInt("class_id"));
                gymClass.setClassName(rs.getString("class_name"));
                gymClass.setClassDatetime(
                        rs.getTimestamp("class_datetime"));
                gymClass.setTrainerId(rs.getInt("trainer_id"));

                classList.add(gymClass);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classList;
    }

    // 운동 수업 등록
    public int insert(GymClass gymClass) {

        int result = 0;

        String sql = "INSERT INTO gym_class " +
                "(class_id, class_name, class_datetime, trainer_id) " +
                "VALUES (?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, gymClass.getClassId());
            pstmt.setString(2, gymClass.getClassName());
            pstmt.setTimestamp(3, gymClass.getClassDatetime());
            pstmt.setInt(4, gymClass.getTrainerId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 운동 수업 수정
    public int update(GymClass gymClass) {

        int result = 0;

        String sql = "UPDATE gym_class SET class_name = ?, " +
                "class_datetime = ?, trainer_id = ? " +
                "WHERE class_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, gymClass.getClassName());
            pstmt.setTimestamp(2, gymClass.getClassDatetime());
            pstmt.setInt(3, gymClass.getTrainerId());
            pstmt.setInt(4, gymClass.getClassId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 운동 수업 삭제
    public int delete(int classId) {

        int result = 0;

        String sql = "DELETE FROM gym_class WHERE class_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, classId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}