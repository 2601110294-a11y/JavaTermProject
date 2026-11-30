package JavaTermProject.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReservationSearchPan extends JPanel {

    private JTextField txtId = new JTextField(15);
    private JTextField txtMemberId = new JTextField(15);
    private JTextField txtClassId = new JTextField(15);
    private JTextField txtDate = new JTextField(15);

    private String[] status = {"예약완료", "취소"};

    private JComboBox<String> comboStatus =
            new JComboBox<>(status);

    private JButton btnInsert = new JButton("등록");
    private JButton btnSelect = new JButton("조회");
    private JButton btnUpdate = new JButton("수정");
    private JButton btnDelete = new JButton("삭제");
    private JButton btnClear = new JButton("초기화");

    private String[] columns = {
            "예약번호", "회원아이디", "수업번호",
            "예약일자", "예약상태"
    };

    private DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private JTable table = new JTable(model);

    public ReservationSearchPan() {

        setLayout(new BorderLayout(10, 10));

        JPanel inputPan = new JPanel(
                new GridLayout(5, 2, 10, 10));

        inputPan.add(new JLabel("예약번호"));
        inputPan.add(txtId);

        inputPan.add(new JLabel("회원아이디"));
        inputPan.add(txtMemberId);

        inputPan.add(new JLabel("수업번호"));
        inputPan.add(txtClassId);

        inputPan.add(new JLabel("예약일자 (yyyy-MM-dd)"));
        inputPan.add(txtDate);

        inputPan.add(new JLabel("예약상태"));
        inputPan.add(comboStatus);

        JPanel buttonPan = new JPanel();

        buttonPan.add(btnInsert);
        buttonPan.add(btnSelect);
        buttonPan.add(btnUpdate);
        buttonPan.add(btnDelete);
        buttonPan.add(btnClear);

        JPanel topPan = new JPanel(new BorderLayout());

        topPan.add(inputPan, BorderLayout.CENTER);
        topPan.add(buttonPan, BorderLayout.SOUTH);

        table.setRowHeight(25);
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        add(topPan, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtMemberId() {
        return txtMemberId;
    }

    public JTextField getTxtClassId() {
        return txtClassId;
    }

    public JTextField getTxtDate() {
        return txtDate;
    }

    public JComboBox<String> getComboStatus() {
        return comboStatus;
    }

    public JButton getBtnInsert() {
        return btnInsert;
    }

    public JButton getBtnSelect() {
        return btnSelect;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public JButton getBtnClear() {
        return btnClear;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public JTable getTable() {
        return table;
    }
}