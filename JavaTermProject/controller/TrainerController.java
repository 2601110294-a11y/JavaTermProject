package JavaTermProject.controller;

import JavaTermProject.domain.Trainer;
import JavaTermProject.repository.TrainerRepository;
import JavaTermProject.view.TrainerSearchPan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class TrainerController extends JPanel {

    private TrainerSearchPan trainerPan;
    private TrainerRepository repository;
    private ArrayList<Trainer> trainerList;

    public TrainerController() {

        trainerPan = new TrainerSearchPan();
        repository = new TrainerRepository();

        setLayout(new BorderLayout());
        add(trainerPan, BorderLayout.CENTER);

        trainerPan.getBtnSelect().addActionListener(e -> select());
        trainerPan.getBtnInsert().addActionListener(e -> insert());
        trainerPan.getBtnUpdate().addActionListener(e -> update());
        trainerPan.getBtnDelete().addActionListener(e -> delete());
        trainerPan.getBtnClear().addActionListener(e -> clear());

        trainerPan.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int row = trainerPan.getTable().getSelectedRow();

                if (row != -1) {

                    Trainer trainer = trainerList.get(row);

                    trainerPan.getTxtId().setText(
                            String.valueOf(trainer.getTrainerId()));

                    trainerPan.getTxtName().setText(
                            trainer.getName());

                    trainerPan.getTxtPhone().setText(
                            trainer.getPhone());

                    trainerPan.getTxtSpecialty().setText(
                            trainer.getSpecialty());

                    trainerPan.getTxtId().setEditable(false);
                }
            }
        });

        select();
    }

    public void select() {

        trainerList = repository.select();

        trainerPan.getModel().setRowCount(0);

        for (Trainer trainer : trainerList) {

            Object[] row = {
                    trainer.getTrainerId(),
                    trainer.getName(),
                    trainer.getPhone(),
                    trainer.getSpecialty()
            };

            trainerPan.getModel().addRow(row);
        }

        clear();
    }

    public Trainer getTrainer() {

        String idText = trainerPan.getTxtId().getText().trim();
        String name = trainerPan.getTxtName().getText().trim();
        String phone = trainerPan.getTxtPhone().getText().trim();
        String specialty = trainerPan.getTxtSpecialty().getText().trim();

        if (idText.isEmpty() || name.isEmpty()
                || phone.isEmpty() || specialty.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "트레이너 정보를 모두 입력해주세요.");

            return null;
        }

        try {

            int id = Integer.parseInt(idText);

            if (id <= 0) {

                JOptionPane.showMessageDialog(this,
                        "트레이너번호는 1 이상이어야 합니다.");

                return null;
            }

            return new Trainer(id, name, phone, specialty);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "트레이너번호는 숫자로 입력해주세요.");

            return null;
        }
    }

    public void insert() {

        Trainer trainer = getTrainer();

        if (trainer == null) {
            return;
        }

        int result = repository.insert(trainer);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "트레이너 등록이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "트레이너 등록에 실패했습니다.");
        }
    }

    public void update() {

        int row = trainerPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "수정할 트레이너를 선택해주세요.");

            return;
        }

        Trainer trainer = getTrainer();

        if (trainer == null) {
            return;
        }

        trainer.setTrainerId(
                trainerList.get(row).getTrainerId());

        int result = repository.update(trainer);

        if (result > 0) {

            JOptionPane.showMessageDialog(this,
                    "트레이너 수정이 완료되었습니다.");

            select();

        } else {

            JOptionPane.showMessageDialog(this,
                    "트레이너 수정에 실패했습니다.");
        }
    }

    public void delete() {

        int row = trainerPan.getTable().getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "삭제할 트레이너를 선택해주세요.");

            return;
        }

        int id = trainerList.get(row).getTrainerId();

        int answer = JOptionPane.showConfirmDialog(
                this,
                "선택한 트레이너를 삭제하시겠습니까?",
                "트레이너 삭제",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            int result = repository.delete(id);

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "트레이너 삭제가 완료되었습니다.");

                select();

            } else {

                JOptionPane.showMessageDialog(this,
                        "트레이너 삭제에 실패했습니다.");
            }
        }
    }

    public void clear() {

        trainerPan.getTxtId().setText("");
        trainerPan.getTxtName().setText("");
        trainerPan.getTxtPhone().setText("");
        trainerPan.getTxtSpecialty().setText("");

        trainerPan.getTxtId().setEditable(true);
        trainerPan.getTable().clearSelection();
    }
}