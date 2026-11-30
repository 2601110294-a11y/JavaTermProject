package JavaTermProject.controller;

import JavaTermProject.domain.GymClass;
import JavaTermProject.repository.GymClassRepository;
import JavaTermProject.view.GymClassSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Timestamp;
import java.util.ArrayList;

public class GymClassController extends JPanel {

    private GymClassSearchPan gymClassPan;
    private GymClassRepository repository;
    private ArrayList<GymClass> gymClassList;

    public GymClassController() {

        gymClassPan = new GymClassSearchPan();
        repository = new GymClassRepository();

        setLayout(new BorderLayout());
        add(gymClassPan, BorderLayout.CENTER);

        gymClassPan.getBtnSelect().addActionListener(e -> select());
        gymClassPan.getBtnInsert().addActionListener(e -> insert());
        gymClassPan.getBtnUpdate().addActionListener(e -> update());
        gymClassPan.getBtnDelete().addActionListener(e -> delete());
        gymClassPan.getBtnClear().addActionListener(e -> clear());

        gymClassPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = gymClassPan.getTable().getSelectedRow();

                if (row != -1) {

                    GymClass gymClass = gymClassList.get(row);

                    gymClassPan.getTxtId().setText(
                            String.valueOf(gymClass.getClassId()));

                    gymClassPan.getTxtName().setText(
                            gymClass.getClassName());

                    gymClassPan.getTxtDatetime().setText(
                            gymClass.getClassDatetime().toString());

                    gymClassPan.getTxtTrainerId().setText(
                            String.valueOf(gymClass.getTrainerId()));

                    gymClassPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        gymClassList = repository.select();

        gymClassPan.getModel().setRowCount(0);

        for (GymClass gymClass : gymClassList) {

            Object[] row = {
                    gymClass.getClassId(),
                    gymClass.getClassName(),
                    gymClass.getClassDatetime(),
                    gymClass.getTrainerId()
            };

            gymClassPan.getModel().addRow(row);
        }

        clear();
    }

    public GymClass getGymClass() {

        String idText = gymClassPan.getTxtId().getText().trim();
        String name = gymClassPan.getTxtName().getText().trim();
        String datetime = gymClassPan.getTxtDatetime().getText().trim();

        String trainerIdText =
                gymClassPan.getTxtTrainerId().getText().trim();

        if (idText.isEmpty() || name.isEmpty()
                || datetime.isEmpty() || trainerIdText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "운동 수업 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int id = Integer.parseInt(idText);
            int trainerId = Integer.parseInt(trainerIdText);

            if (id <= 0 || trainerId <= 0) {

                JOptionPane.showMessageDialog(this,
                        "번호는 1 이상이어야 합니다.");

                return null;
            }

            Timestamp classDatetime = Timestamp.valueOf(datetime);

            return new GymClass(id, name, classDatetime, trainerId);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "수업번호와 트레이너번호는 숫자로 입력해주세요.");

            return null;

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this,
                    "수업일정은 yyyy-MM-dd HH:mm:ss 형식으로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        GymClass gymClass = getGymClass();

        if (gymClass == null) {
            return;
        }

        int result = repository.insert(gymClass);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "운동 수업 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "운동 수업 등록에 실패했습니다.\n" +
                            "수업번호와 트레이너번호를 확인해주세요.");
        }
    }

    public void update() {

        int row = gymClassPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 운동 수업을 선택해주세요.");

            return;
        }

        GymClass gymClass = getGymClass();

        if (gymClass == null) {
            return;
        }

        gymClass.setClassId(
                gymClassList.get(row).getClassId());

        int result = repository.update(gymClass);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "운동 수업 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "운동 수업 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = gymClassPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 운동 수업을 선택해주세요.");

            return;
        }

        int id = gymClassList.get(row).getClassId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 운동 수업을 삭제하시겠습니까?",
                "운동 수업 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "운동 수업 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "운동 수업 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        gymClassPan.getTxtId().setText("");
        gymClassPan.getTxtName().setText("");
        gymClassPan.getTxtDatetime().setText("");
        gymClassPan.getTxtTrainerId().setText("");

        gymClassPan.getTxtId().setEditable(true);
        gymClassPan.getTable().clearSelection();
    }
}