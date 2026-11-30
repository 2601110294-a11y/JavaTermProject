package JavaTermProject.controller;

import JavaTermProject.domain.Member;
import JavaTermProject.repository.MemberRepository;
import JavaTermProject.view.MemberSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MemberController extends JPanel {

    private MemberSearchPan memberPan;
    private MemberRepository repository;
    private ArrayList<Member> memberList;

    public MemberController() {

        memberPan = new MemberSearchPan();
        repository = new MemberRepository();

        setLayout(new BorderLayout());
        add(memberPan, BorderLayout.CENTER);

        memberPan.getBtnSelect().addActionListener(e -> select());
        memberPan.getBtnInsert().addActionListener(e -> insert());
        memberPan.getBtnUpdate().addActionListener(e -> update());
        memberPan.getBtnDelete().addActionListener(e -> delete());
        memberPan.getBtnClear().addActionListener(e -> clear());

        memberPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = memberPan.getTable().getSelectedRow();

                if (row != -1) {

                    Member member = memberList.get(row);

                    memberPan.getTxtId().setText(member.getMemberId());
                    memberPan.getTxtPassword().setText("");
                    memberPan.getTxtName().setText(member.getName());
                    memberPan.getTxtAge().setText(
                            String.valueOf(member.getAge()));
                    memberPan.getTxtPhone().setText(member.getPhone());

                    memberPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        memberList = repository.select();

        memberPan.getModel().setRowCount(0);

        for (Member member : memberList) {

            Object[] row = {
                    member.getMemberId(),
                    member.getName(),
                    member.getAge(),
                    member.getPhone()
            };

            memberPan.getModel().addRow(row);
        }

        clear();
    }

    public Member getMember() {

        String id = memberPan.getTxtId().getText().trim();

        String password = new String(
                memberPan.getTxtPassword().getPassword());

        String name = memberPan.getTxtName().getText().trim();
        String ageText = memberPan.getTxtAge().getText().trim();
        String phone = memberPan.getTxtPhone().getText().trim();

        if (id.isEmpty() || name.isEmpty()
                || ageText.isEmpty() || phone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "회원 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int age = Integer.parseInt(ageText);

            if (age < 0) {
                JOptionPane.showMessageDialog(this,
                        "올바른 나이를 입력해주세요.");
                return null;
            }

            return new Member(id, password, name, age, phone);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "나이는 숫자로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        Member member = getMember();

        if (member == null) {
            return;
        }

        if (member.getPassword().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "비밀번호를 입력해주세요.");

            return;
        }

        int result = repository.insert(member);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "회원 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "회원 등록에 실패했습니다.");
        }
    }

    public void update() {

        int row = memberPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 회원을 선택해주세요.");

            return;
        }

        Member member = getMember();

        if (member == null) {
            return;
        }

        member.setMemberId(memberList.get(row).getMemberId());

        if (member.getPassword().isEmpty()) {
            member.setPassword(memberList.get(row).getPassword());
        }

        int result = repository.update(member);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "회원 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "회원 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = memberPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 회원을 선택해주세요.");

            return;
        }

        String id = memberList.get(row).getMemberId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 회원을 삭제하시겠습니까?",
                "회원 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "회원 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "회원 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        memberPan.getTxtId().setText("");
        memberPan.getTxtPassword().setText("");
        memberPan.getTxtName().setText("");
        memberPan.getTxtAge().setText("");
        memberPan.getTxtPhone().setText("");

        memberPan.getTxtId().setEditable(true);
        memberPan.getTable().clearSelection();
    }
}