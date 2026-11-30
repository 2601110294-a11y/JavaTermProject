package JavaTermProject.controller;

import JavaTermProject.domain.Reservation;
import JavaTermProject.repository.ReservationRepository;
import JavaTermProject.view.ReservationSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.util.ArrayList;

public class ReservationController extends JPanel {

    private ReservationSearchPan reservationPan;
    private ReservationRepository repository;
    private ArrayList<Reservation> reservationList;

    public ReservationController() {

        reservationPan = new ReservationSearchPan();
        repository = new ReservationRepository();

        setLayout(new BorderLayout());
        add(reservationPan, BorderLayout.CENTER);

        reservationPan.getBtnSelect().addActionListener(e -> select());
        reservationPan.getBtnInsert().addActionListener(e -> insert());
        reservationPan.getBtnUpdate().addActionListener(e -> update());
        reservationPan.getBtnDelete().addActionListener(e -> delete());
        reservationPan.getBtnClear().addActionListener(e -> clear());

        reservationPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = reservationPan.getTable().getSelectedRow();

                if (row != -1) {

                    Reservation reservation = reservationList.get(row);

                    reservationPan.getTxtId().setText(
                            String.valueOf(reservation.getReservationId()));

                    reservationPan.getTxtMemberId().setText(
                            reservation.getMemberId());

                    reservationPan.getTxtClassId().setText(
                            String.valueOf(reservation.getClassId()));

                    reservationPan.getTxtDate().setText(
                            reservation.getReservationDate().toString());

                    reservationPan.getComboStatus().setSelectedItem(
                            reservation.getReservationStatus());

                    reservationPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        reservationList = repository.select();

        reservationPan.getModel().setRowCount(0);

        for (Reservation reservation : reservationList) {

            Object[] row = {
                    reservation.getReservationId(),
                    reservation.getMemberId(),
                    reservation.getClassId(),
                    reservation.getReservationDate(),
                    reservation.getReservationStatus()
            };

            reservationPan.getModel().addRow(row);
        }

        clear();
    }

    public Reservation getReservation() {

        String idText = reservationPan.getTxtId().getText().trim();

        String memberId =
                reservationPan.getTxtMemberId().getText().trim();

        String classIdText =
                reservationPan.getTxtClassId().getText().trim();

        String dateText =
                reservationPan.getTxtDate().getText().trim();

        String status = (String)
                reservationPan.getComboStatus().getSelectedItem();

        if (idText.isEmpty() || memberId.isEmpty()
                || classIdText.isEmpty() || dateText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "예약 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int id = Integer.parseInt(idText);
            int classId = Integer.parseInt(classIdText);

            if (id <= 0 || classId <= 0) {

                JOptionPane.showMessageDialog(this,
                        "번호는 1 이상이어야 합니다.");

                return null;
            }

            Date date = Date.valueOf(dateText);

            if (!date.toString().equals(dateText)) {

                JOptionPane.showMessageDialog(this,
                        "올바른 예약일자를 입력해주세요.");

                return null;
            }

            return new Reservation(
                    id, memberId, classId, date, status);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "예약번호와 수업번호는 숫자로 입력해주세요.");

            return null;

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this,
                    "예약일자는 yyyy-MM-dd 형식으로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        Reservation reservation = getReservation();

        if (reservation == null) {
            return;
        }

        int result = repository.insert(reservation);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "예약 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "예약 등록에 실패했습니다.\n" +
                            "예약번호, 회원아이디, 수업번호를 확인해주세요.");
        }
    }

    public void update() {

        int row = reservationPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 예약을 선택해주세요.");

            return;
        }

        Reservation reservation = getReservation();

        if (reservation == null) {
            return;
        }

        reservation.setReservationId(
                reservationList.get(row).getReservationId());

        int result = repository.update(reservation);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "예약 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "예약 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = reservationPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 예약을 선택해주세요.");

            return;
        }

        int id = reservationList.get(row).getReservationId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 예약을 삭제하시겠습니까?",
                "예약 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "예약 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "예약 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        reservationPan.getTxtId().setText("");
        reservationPan.getTxtMemberId().setText("");
        reservationPan.getTxtClassId().setText("");
        reservationPan.getTxtDate().setText("");

        reservationPan.getComboStatus().setSelectedIndex(0);

        reservationPan.getTxtId().setEditable(true);
        reservationPan.getTable().clearSelection();
    }
}