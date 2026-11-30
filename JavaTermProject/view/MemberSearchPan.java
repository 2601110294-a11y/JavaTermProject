package JavaTermProject.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MemberSearchPan extends JPanel {

    private JTextField txtId = new JTextField(15);
    private JPasswordField txtPassword = new JPasswordField(15);
    private JTextField txtName = new JTextField(15);
    private JTextField txtAge = new JTextField(15);
    private JTextField txtPhone = new JTextField(15);

    private JButton btnInsert = new JButton("등록");
    private JButton btnSelect = new JButton("조회");
    private JButton btnUpdate = new JButton("수정");
    private JButton btnDelete = new JButton("삭제");
    private JButton btnClear = new JButton("초기화");

    private String[] columns = {
            "회원아이디", "이름", "나이", "연락처"
    };

    private DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private JTable table = new JTable(model);

    public MemberSearchPan() {

        setLayout(new BorderLayout(10, 10));

        JPanel inputPan = new JPanel(new GridLayout(5, 2, 10, 10));

        inputPan.add(new JLabel("회원아이디"));
        inputPan.add(txtId);

        inputPan.add(new JLabel("비밀번호"));
        inputPan.add(txtPassword);

        inputPan.add(new JLabel("이름"));
        inputPan.add(txtName);

        inputPan.add(new JLabel("나이"));
        inputPan.add(txtAge);

        inputPan.add(new JLabel("연락처"));
        inputPan.add(txtPhone);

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
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(topPan, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JPasswordField getTxtPassword() {
        return txtPassword;
    }

    public JTextField getTxtName() {
        return txtName;
    }

    public JTextField getTxtAge() {
        return txtAge;
    }

    public JTextField getTxtPhone() {
        return txtPhone;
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