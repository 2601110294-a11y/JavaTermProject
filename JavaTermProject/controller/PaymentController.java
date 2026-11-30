package JavaTermProject.controller;

import JavaTermProject.domain.Payment;
import JavaTermProject.repository.PaymentRepository;
import JavaTermProject.view.PaymentSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.util.ArrayList;

public class PaymentController extends JPanel {

    private PaymentSearchPan paymentPan;
    private PaymentRepository repository;
    private ArrayList<Payment> paymentList;

    public PaymentController() {

        paymentPan = new PaymentSearchPan();
        repository = new PaymentRepository();

        setLayout(new BorderLayout());
        add(paymentPan, BorderLayout.CENTER);

        paymentPan.getBtnSelect().addActionListener(e -> select());
        paymentPan.getBtnInsert().addActionListener(e -> insert());
        paymentPan.getBtnUpdate().addActionListener(e -> update());
        paymentPan.getBtnDelete().addActionListener(e -> delete());
        paymentPan.getBtnClear().addActionListener(e -> clear());

        paymentPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = paymentPan.getTable().getSelectedRow();

                if (row != -1) {

                    Payment payment = paymentList.get(row);

                    paymentPan.getTxtId().setText(
                            String.valueOf(payment.getPaymentId()));

                    paymentPan.getTxtMemberId().setText(
                            payment.getMemberId());

                    paymentPan.getTxtMembershipId().setText(
                            String.valueOf(payment.getMembershipId()));

                    paymentPan.getTxtAmount().setText(
                            String.valueOf(payment.getAmount()));

                    paymentPan.getTxtDate().setText(
                            payment.getPaymentDate().toString());

                    paymentPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        paymentList = repository.select();

        paymentPan.getModel().setRowCount(0);

        for (Payment payment : paymentList) {

            Object[] row = {
                    payment.getPaymentId(),
                    payment.getMemberId(),
                    payment.getMembershipId(),
                    payment.getAmount(),
                    payment.getPaymentDate()
            };

            paymentPan.getModel().addRow(row);
        }

        clear();
    }

    public Payment getPayment() {

        String idText =
                paymentPan.getTxtId().getText().trim();

        String memberId =
                paymentPan.getTxtMemberId().getText().trim();

        String membershipIdText =
                paymentPan.getTxtMembershipId().getText().trim();

        String amountText =
                paymentPan.getTxtAmount().getText().trim();

        String dateText =
                paymentPan.getTxtDate().getText().trim();

        if (idText.isEmpty() || memberId.isEmpty()
                || membershipIdText.isEmpty()
                || amountText.isEmpty() || dateText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "결제 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int id = Integer.parseInt(idText);
            int membershipId = Integer.parseInt(membershipIdText);
            int amount = Integer.parseInt(amountText);

            if (id <= 0 || membershipId <= 0 || amount < 0) {

                JOptionPane.showMessageDialog(this,
                        "결제번호, 이용권번호, 결제금액을 확인해주세요.");

                return null;
            }

            Date date = Date.valueOf(dateText);

            if (!date.toString().equals(dateText)) {

                JOptionPane.showMessageDialog(this,
                        "올바른 결제일자를 입력해주세요.");

                return null;
            }

            return new Payment(
                    id, memberId, membershipId, amount, date);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "결제번호, 이용권번호, 결제금액은 숫자로 입력해주세요.");

            return null;

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this,
                    "결제일자는 yyyy-MM-dd 형식으로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        Payment payment = getPayment();

        if (payment == null) {
            return;
        }

        int result = repository.insert(payment);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "결제 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "결제 등록에 실패했습니다.\n" +
                            "결제번호, 회원아이디, 이용권번호를 확인해주세요.");
        }
    }

    public void update() {

        int row = paymentPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 결제 내역을 선택해주세요.");

            return;
        }

        Payment payment = getPayment();

        if (payment == null) {
            return;
        }

        payment.setPaymentId(
                paymentList.get(row).getPaymentId());

        int result = repository.update(payment);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "결제 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "결제 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = paymentPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 결제 내역을 선택해주세요.");

            return;
        }

        int id = paymentList.get(row).getPaymentId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 결제 내역을 삭제하시겠습니까?",
                "결제 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "결제 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "결제 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        paymentPan.getTxtId().setText("");
        paymentPan.getTxtMemberId().setText("");
        paymentPan.getTxtMembershipId().setText("");
        paymentPan.getTxtAmount().setText("");
        paymentPan.getTxtDate().setText("");

        paymentPan.getTxtId().setEditable(true);
        paymentPan.getTable().clearSelection();
    }
}