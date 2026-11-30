package JavaTermProject.controller;

import JavaTermProject.domain.Membership;
import JavaTermProject.repository.MembershipRepository;
import JavaTermProject.view.MembershipSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MembershipController extends JPanel {

    private MembershipSearchPan membershipPan;
    private MembershipRepository repository;
    private ArrayList<Membership> membershipList;

    public MembershipController() {

        membershipPan = new MembershipSearchPan();
        repository = new MembershipRepository();

        setLayout(new BorderLayout());
        add(membershipPan, BorderLayout.CENTER);

        membershipPan.getBtnSelect().addActionListener(e -> select());
        membershipPan.getBtnInsert().addActionListener(e -> insert());
        membershipPan.getBtnUpdate().addActionListener(e -> update());
        membershipPan.getBtnDelete().addActionListener(e -> delete());
        membershipPan.getBtnClear().addActionListener(e -> clear());

        membershipPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = membershipPan.getTable().getSelectedRow();

                if (row != -1) {

                    Membership membership = membershipList.get(row);

                    membershipPan.getTxtId().setText(
                            String.valueOf(membership.getMembershipId()));

                    membershipPan.getTxtType().setText(
                            membership.getMembershipType());

                    membershipPan.getTxtPrice().setText(
                            String.valueOf(membership.getPrice()));

                    membershipPan.getTxtDuration().setText(
                            String.valueOf(membership.getDuration()));

                    membershipPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        membershipList = repository.select();

        membershipPan.getModel().setRowCount(0);

        for (Membership membership : membershipList) {

            Object[] row = {
                    membership.getMembershipId(),
                    membership.getMembershipType(),
                    membership.getPrice(),
                    membership.getDuration()
            };

            membershipPan.getModel().addRow(row);
        }

        clear();
    }

    public Membership getMembership() {

        String idText =
                membershipPan.getTxtId().getText().trim();

        String type =
                membershipPan.getTxtType().getText().trim();

        String priceText =
                membershipPan.getTxtPrice().getText().trim();

        String durationText =
                membershipPan.getTxtDuration().getText().trim();

        if (idText.isEmpty() || type.isEmpty()
                || priceText.isEmpty() || durationText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "이용권 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int id = Integer.parseInt(idText);
            int price = Integer.parseInt(priceText);
            int duration = Integer.parseInt(durationText);

            if (id <= 0 || price < 0 || duration <= 0) {

                JOptionPane.showMessageDialog(this,
                        "이용권번호, 가격, 이용기간을 확인해주세요.");

                return null;
            }

            return new Membership(id, type, price, duration);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "이용권번호, 가격, 이용기간은 숫자로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        Membership membership = getMembership();

        if (membership == null) {
            return;
        }

        int result = repository.insert(membership);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "이용권 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "이용권 등록에 실패했습니다.");
        }
    }

    public void update() {

        int row = membershipPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 이용권을 선택해주세요.");

            return;
        }

        Membership membership = getMembership();

        if (membership == null) {
            return;
        }

        membership.setMembershipId(
                membershipList.get(row).getMembershipId());

        int result = repository.update(membership);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "이용권 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "이용권 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = membershipPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 이용권을 선택해주세요.");

            return;
        }

        int id = membershipList.get(row).getMembershipId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 이용권을 삭제하시겠습니까?",
                "이용권 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "이용권 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "이용권 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        membershipPan.getTxtId().setText("");
        membershipPan.getTxtType().setText("");
        membershipPan.getTxtPrice().setText("");
        membershipPan.getTxtDuration().setText("");

        membershipPan.getTxtId().setEditable(true);
        membershipPan.getTable().clearSelection();
    }
}