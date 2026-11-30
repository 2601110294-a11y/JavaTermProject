package JavaTermProject.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MembershipSearchPan extends JPanel {

    private JTextField txtId = new JTextField(15);
    private JTextField txtType = new JTextField(15);
    private JTextField txtPrice = new JTextField(15);
    private JTextField txtDuration = new JTextField(15);

    private JButton btnInsert = new JButton("등록");
    private JButton btnSelect = new JButton("조회");
    private JButton btnUpdate = new JButton("수정");
    private JButton btnDelete = new JButton("삭제");
    private JButton btnClear = new JButton("초기화");

    private String[] columns = {
            "이용권번호", "이용권종류", "가격(원)", "이용기간(일)"
    };

    private DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private JTable table = new JTable(model);

    public MembershipSearchPan() {

        setLayout(new BorderLayout(10, 10));

        JPanel inputPan = new JPanel(
                new GridLayout(4, 2, 10, 10));

        inputPan.add(new JLabel("이용권번호"));
        inputPan.add(txtId);

        inputPan.add(new JLabel("이용권종류"));
        inputPan.add(txtType);

        inputPan.add(new JLabel("가격(원)"));
        inputPan.add(txtPrice);

        inputPan.add(new JLabel("이용기간(일)"));
        inputPan.add(txtDuration);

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

    public JTextField getTxtType() {
        return txtType;
    }

    public JTextField getTxtPrice() {
        return txtPrice;
    }

    public JTextField getTxtDuration() {
        return txtDuration;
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