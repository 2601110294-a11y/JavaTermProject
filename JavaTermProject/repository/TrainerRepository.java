package JavaTermProject.repository;

import JavaTermProject.domain.Trainer;

import java.sql.*;
import java.util.ArrayList;

public class TrainerRepository {

    // 트레이너 조회
    public ArrayList<Trainer> select() {

        ArrayList<Trainer> trainerList = new ArrayList<>();

        String sql = "SELECT * FROM trainer ORDER BY trainer_id";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Trainer trainer = new Trainer();

                trainer.setTrainerId(rs.getInt("trainer_id"));
                trainer.setName(rs.getString("name"));
                trainer.setPhone(rs.getString("phone"));
                trainer.setSpecialty(rs.getString("specialty"));

                trainerList.add(trainer);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return trainerList;
    }

    // 트레이너 등록
    public int insert(Trainer trainer) {

        int result = 0;

        String sql = "INSERT INTO trainer " +
                "(trainer_id, name, phone, specialty) " +
                "VALUES (?, ?, ?, ?)";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, trainer.getTrainerId());
            pstmt.setString(2, trainer.getName());
            pstmt.setString(3, trainer.getPhone());
            pstmt.setString(4, trainer.getSpecialty());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 트레이너 수정
    public int update(Trainer trainer) {

        int result = 0;

        String sql = "UPDATE trainer SET name = ?, " +
                "phone = ?, specialty = ? " +
                "WHERE trainer_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, trainer.getName());
            pstmt.setString(2, trainer.getPhone());
            pstmt.setString(3, trainer.getSpecialty());
            pstmt.setInt(4, trainer.getTrainerId());

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // 트레이너 삭제
    public int delete(int trainerId) {

        int result = 0;

        String sql = "DELETE FROM trainer WHERE trainer_id = ?";

        try {
            Connection con = JDBCConnector.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, trainerId);

            result = pstmt.executeUpdate();

            pstmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}