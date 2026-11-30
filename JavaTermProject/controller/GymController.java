package JavaTermProject.controller;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GymController extends JFrame {

    private JTabbedPane tabbedPane =
            new JTabbedPane(JTabbedPane.TOP);

    private Color navy = new Color(20, 36, 59);
    private Color blue = new Color(37, 99, 235);
    private Color green = new Color(5, 150, 105);
    private Color red = new Color(220, 38, 38);
    private Color gray = new Color(100, 116, 139);

    private Color background = new Color(241, 245, 249);
    private Color textColor = new Color(51, 65, 85);
    private Color borderColor = new Color(203, 213, 225);

    private Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 14);

    private Font boldFont =
            new Font("맑은 고딕", Font.BOLD, 14);

    public GymController() {

        MemberController memberController =
                new MemberController();

        TrainerController trainerController =
                new TrainerController();

        GymClassController gymClassController =
                new GymClassController();

        ReservationController reservationController =
                new ReservationController();

        MembershipController membershipController =
                new MembershipController();

        PaymentController paymentController =
                new PaymentController();

        // 관리 화면 추가
        tabbedPane.addTab("회원 관리", memberController);
        tabbedPane.addTab("트레이너 관리", trainerController);
        tabbedPane.addTab("운동 수업 관리", gymClassController);
        tabbedPane.addTab("예약 관리", reservationController);
        tabbedPane.addTab("이용권 관리", membershipController);
        tabbedPane.addTab("결제 관리", paymentController);

        // 상단 제목 영역
        JPanel headerPan = new JPanel(new BorderLayout());

        headerPan.setBackground(navy);

        headerPan.setBorder(
                BorderFactory.createEmptyBorder(
                        18, 25, 18, 25)
        );

        JPanel titlePan = new JPanel(new GridLayout(2, 1));

        titlePan.setBackground(navy);

        JLabel title = new JLabel("GYM MANAGEMENT");

        title.setFont(
                new Font("맑은 고딕", Font.BOLD, 27)
        );

        title.setForeground(Color.WHITE);

        JLabel subTitle =
                new JLabel("헬스장 회원 관리 시스템");

        subTitle.setFont(normalFont);

        subTitle.setForeground(
                new Color(185, 201, 220)
        );

        titlePan.add(title);
        titlePan.add(subTitle);

        headerPan.add(titlePan, BorderLayout.WEST);

        JLabel systemLabel = new JLabel("관리자 시스템");

        systemLabel.setFont(boldFont);
        systemLabel.setForeground(Color.WHITE);

        headerPan.add(systemLabel, BorderLayout.EAST);

        // 메뉴 탭 디자인
        tabbedPane.setFont(boldFont);
        tabbedPane.setBackground(background);
        tabbedPane.setForeground(textColor);

        for (int i = 0; i < tabbedPane.getTabCount(); i++) {

            JLabel tabLabel = new JLabel(
                    tabbedPane.getTitleAt(i),
                    SwingConstants.CENTER
            );

            tabLabel.setFont(boldFont);
            tabLabel.setOpaque(true);

            tabLabel.setPreferredSize(
                    new Dimension(145, 38)
            );

            tabLabel.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            final int index = i;

            tabLabel.addMouseListener(new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {
                    tabbedPane.setSelectedIndex(index);
                }
            });

            tabbedPane.setTabComponentAt(i, tabLabel);
        }

        // 각 관리 화면 디자인 적용
        applyDesign(memberController);
        applyDesign(trainerController);
        applyDesign(gymClassController);
        applyDesign(reservationController);
        applyDesign(membershipController);
        applyDesign(paymentController);

        // 선택된 메뉴 색상 변경
        tabbedPane.addChangeListener(e -> {
            changeTabColor();
        });

        changeTabColor();

        // 가운데 영역
        JPanel centerPan = new JPanel(new BorderLayout());

        centerPan.setBackground(background);

        centerPan.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 20, 12, 20)
        );

        centerPan.add(tabbedPane, BorderLayout.CENTER);

        // 하단 영역
        JPanel bottomPan = new JPanel(new BorderLayout());

        bottomPan.setBackground(navy);

        bottomPan.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 20, 10, 20)
        );

        JLabel bottomLabel =
                new JLabel("GYM MANAGEMENT SYSTEM");

        bottomLabel.setFont(
                new Font("맑은 고딕", Font.PLAIN, 12)
        );

        bottomLabel.setForeground(Color.WHITE);

        JLabel infoLabel = new JLabel("회원 및 시설 관리");

        infoLabel.setFont(
                new Font("맑은 고딕", Font.PLAIN, 12)
        );

        infoLabel.setForeground(Color.WHITE);

        bottomPan.add(bottomLabel, BorderLayout.WEST);
        bottomPan.add(infoLabel, BorderLayout.EAST);

        // 전체 화면 구성
        setLayout(new BorderLayout());

        add(headerPan, BorderLayout.NORTH);
        add(centerPan, BorderLayout.CENTER);
        add(bottomPan, BorderLayout.SOUTH);

        setTitle("헬스장 회원 관리 시스템");

        setSize(1150, 780);

        setMinimumSize(new Dimension(1000, 650));

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // 선택된 메뉴 색상 변경
    public void changeTabColor() {

        for (int i = 0; i < tabbedPane.getTabCount(); i++) {

            JLabel label = (JLabel)
                    tabbedPane.getTabComponentAt(i);

            if (i == tabbedPane.getSelectedIndex()) {

                label.setBackground(blue);
                label.setForeground(Color.WHITE);

            } else {

                label.setBackground(Color.WHITE);
                label.setForeground(textColor);
            }
        }
    }

    // 입력창을 가로 2열로 배치
    public void changeInputLayout(JPanel panel) {

        Component[] components = panel.getComponents();

        panel.removeAll();

        panel.setLayout(new GridBagLayout());

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 20, 12, 20)
        );

        for (int i = 0; i < components.length; i++) {

            GridBagConstraints gbc =
                    new GridBagConstraints();

            int fieldIndex = i / 2;

            gbc.gridy = fieldIndex / 2;

            gbc.gridx =
                    (fieldIndex % 2) * 2 + (i % 2);

            gbc.insets = new Insets(5, 8, 5, 8);

            gbc.anchor = GridBagConstraints.WEST;

            if (i % 2 == 0) {

                gbc.weightx = 0;
                gbc.fill = GridBagConstraints.NONE;

            } else {

                gbc.weightx = 1;
                gbc.fill = GridBagConstraints.HORIZONTAL;
            }

            panel.add(components[i], gbc);
        }
    }

    // 전체 화면 공통 디자인
    public void applyDesign(Container container) {

        container.setBackground(Color.WHITE);

        for (Component component : container.getComponents()) {

            component.setFont(normalFont);

            // JPanel 디자인
            if (component instanceof JPanel) {

                JPanel panel = (JPanel) component;

                panel.setBackground(Color.WHITE);

                if (panel.getLayout() instanceof GridLayout) {

                    GridLayout grid =
                            (GridLayout) panel.getLayout();

                    if (grid.getColumns() == 2) {

                        changeInputLayout(panel);
                    }
                }

                if (panel.getLayout() instanceof FlowLayout) {

                    FlowLayout flow =
                            (FlowLayout) panel.getLayout();

                    flow.setHgap(10);
                    flow.setVgap(10);
                }
            }

            // 항목 이름 디자인
            if (component instanceof JLabel) {

                JLabel label = (JLabel) component;

                label.setFont(boldFont);
                label.setForeground(textColor);
            }

            // 입력창 디자인
            if (component instanceof JTextField) {

                JTextField textField =
                        (JTextField) component;

                textField.setBackground(Color.WHITE);
                textField.setForeground(textColor);

                textField.setPreferredSize(
                        new Dimension(230, 32)
                );

                textField.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        borderColor
                                ),
                                BorderFactory.createEmptyBorder(
                                        4, 8, 4, 8
                                )
                        )
                );
            }

            // 콤보박스 디자인
            if (component instanceof JComboBox) {

                JComboBox<?> comboBox =
                        (JComboBox<?>) component;

                comboBox.setBackground(Color.WHITE);
                comboBox.setForeground(textColor);

                comboBox.setPreferredSize(
                        new Dimension(230, 32)
                );
            }

            // 버튼 디자인
            if (component instanceof JButton) {

                JButton button = (JButton) component;

                button.setFont(boldFont);
                button.setForeground(Color.WHITE);

                button.setPreferredSize(
                        new Dimension(105, 36)
                );

                button.setFocusPainted(false);
                button.setBorderPainted(false);
                button.setOpaque(true);

                button.setCursor(
                        new Cursor(Cursor.HAND_CURSOR)
                );

                if (button.getText().equals("등록")) {

                    button.setBackground(blue);

                } else if (button.getText().equals("조회")) {

                    button.setBackground(navy);

                } else if (button.getText().equals("수정")) {

                    button.setBackground(green);

                } else if (button.getText().equals("삭제")) {

                    button.setBackground(red);

                } else if (button.getText().equals("초기화")) {

                    button.setBackground(gray);
                }

                // 마우스 hover 효과
                Color originalColor = button.getBackground();

                button.addMouseListener(new MouseAdapter() {

                    @Override
                    public void mouseEntered(MouseEvent e) {

                        button.setBackground(
                                originalColor.brighter()
                        );
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {

                        button.setBackground(originalColor);
                    }
                });
            }

            // 테이블 디자인
            if (component instanceof JTable) {

                JTable table = (JTable) component;

                table.setFont(normalFont);
                table.setRowHeight(36);

                table.setBackground(Color.WHITE);
                table.setForeground(textColor);

                table.setGridColor(
                        new Color(226, 232, 240)
                );

                table.setSelectionBackground(
                        new Color(219, 234, 254)
                );

                table.setSelectionForeground(navy);

                table.setShowVerticalLines(false);
                table.setFillsViewportHeight(true);

                JTableHeader header =
                        table.getTableHeader();

                header.setFont(boldFont);
                header.setBackground(navy);
                header.setForeground(Color.WHITE);
                header.setOpaque(true);

                header.setPreferredSize(
                        new Dimension(0, 38)
                );

                header.setReorderingAllowed(false);
            }

            // 스크롤 영역 디자인
            if (component instanceof JScrollPane) {

                JScrollPane scrollPane =
                        (JScrollPane) component;

                scrollPane.getViewport().setBackground(
                        Color.WHITE
                );

                scrollPane.setBorder(
                        BorderFactory.createLineBorder(
                                borderColor
                        )
                );
            }

            // 내부 컴포넌트에도 디자인 적용
            if (component instanceof Container
                    && !(component instanceof JTable)
                    && !(component instanceof JComboBox)
                    && !(component instanceof JButton)
                    && !(component instanceof JTextField)
                    && !(component instanceof JTableHeader)) {

                applyDesign((Container) component);
            }
        }
    }

    public static void main(String[] args) {

        new GymController();
    }
}