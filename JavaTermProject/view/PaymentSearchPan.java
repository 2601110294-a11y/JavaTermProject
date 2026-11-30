package JavaTermProject.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PaymentSearchPan extends JPanel {

    private JTextField txtId = new JTextField(15);
    private JTextField txtMemberId = new JTextField(15);
    private JTextField txtMembershipId = new JTextField(15);
    private JTextField txtAmount = new JTextField(15);
    private JTextField txtDate = new JTextField(15);

    private JButton btnInsert = new JButton("등록");
    private JButton btnSelect = new JButton("조회");
    private JButton btnUpdate = new JButton("수정");
    private JButton btnDelete = new JButton("삭제");
    private JButton btnClear = new JButton("초기화");

    private String[] columns = {
            "결제번호", "회원아이디", "이용권번호",
            "결제금액(원)", "결제일자"
    };

    private DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private JTable table = new JTable(model);

    public PaymentSearchPan() {

        setLayout(new BorderLayout(10, 10));

        JPanel inputPan = new JPanel(
                new GridLayout(5, 2, 10, 10));

        inputPan.add(new JLabel("결제번호"));
        inputPan.add(txtId);

        inputPan.add(new JLabel("회원아이디"));
        inputPan.add(txtMemberId);

        inputPan.add(new JLabel("이용권번호"));
        inputPan.add(txtMembershipId);

        inputPan.add(new JLabel("결제금액(원)"));
        inputPan.add(txtAmount);

        inputPan.add(new JLabel("결제일자 (yyyy-MM-dd)"));
        inputPan.add(txtDate);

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

    public JTextField getTxtMembershipId() {
        return txtMembershipId;
    }

    public JTextField getTxtAmount() {
        return txtAmount;
    }

    public JTextField getTxtDate() {
        return txtDate;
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