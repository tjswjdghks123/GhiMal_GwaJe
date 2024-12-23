package vaa;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * ChiMal_GwaJe
 * 
 * 학점 계산기 프로그램으로, 사용자가 입력한 과목과 학점을 저장 및 관리하며,
 * 평균 학점을 계산하거나 기록을 출력하는 기능을 제공.
 * 
 * 작성자는 OpenAI ChatGPT의 여러 도움을 받아 코드를 작성했습니다.
 */
public class ChiMal_GwaJe extends JFrame {

    JPanel northPanel, centerPanel, southPanel;
    JLabel subjectLabel, scoreLabel;
    JTextField subjectField, scoreField;
    JButton addButton, deleteButton, calculateButton, result, historyButton;
    DefaultTableModel tableModel;
    JTable table;
    JScrollPane tableScroll;
    double hak1; 
    String subject;
    String grade;
    String outputFile = "C:/Users/s9222/OneDrive/바탕 화면/yourScore.csv";

    HashMap<String, String> subjectMap = new HashMap<>();
    List<String> history = new ArrayList<>();

    /**
     * ChiMal_GwaJe 생성자
     * 
     * JFrame을 초기화하고, GUI 패널을 설정.
     */
    ChiMal_GwaJe() {
        setTitle("기말 과제 (학점 계산기)");
        setSize(450, 600);

        setLayout(new BorderLayout());

        NorthPanel();
        CenterPanel();
        SouthPanel();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * NorthPanel
     * 
     * 사용자 입력을 받는 상단 패널을 초기화.
     * - 과목 이름 입력 필드
     * - 학점 입력 필드
     * - 추가, 삭제, 학점 기록 버튼
     */
    void NorthPanel() {

        northPanel = new JPanel();

        subjectLabel = new JLabel("과목 이름: ");
        subjectField = new JTextField(10);
        scoreField = new JTextField(10);
        addButton = new JButton("추가");
        deleteButton = new JButton("삭제");
        historyButton = new JButton("학점 기록");

        addButton.addActionListener(ea -> {
            subject = subjectField.getText().trim();
            grade = scoreField.getText().trim().toUpperCase();

            if (subject.isEmpty() || grade.isEmpty()) {
                JOptionPane.showMessageDialog(this, "과목 이름과 학점을 모두 입력해주십시오.", "오류", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!isValidGrade(grade)) {
                JOptionPane.showMessageDialog(this, "본인이 받은 학점을 입력하십시오.", "오류", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!subjectMap.containsKey(subject)) {
                subjectMap.put(subject, grade);
                history.add("Added: " + subject + " - " + grade);
                updateTable();
                subjectField.setText("");
                scoreField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "이미 추가된 과목입니다.", "오류", JOptionPane.WARNING_MESSAGE);
            }
        });

        deleteButton.addActionListener(e -> {
            String subject = subjectField.getText().trim();
            if (subject.isEmpty() || !subjectMap.containsKey(subject)) {
                JOptionPane.showMessageDialog(this, "삭제할 과목 이름을 입력해주십시오.", "오류", JOptionPane.WARNING_MESSAGE);
                return;
            }
            subjectMap.remove(subject);
            history.add("Deleted: " + subject);
            updateTable();
            subjectField.setText("");
        });

        historyButton.addActionListener(e -> {
            StringBuilder log = new StringBuilder("작업 내역:\n");
            for (String record : history) {
                log.append(record).append("\n");
            }
            JOptionPane.showMessageDialog(this, log.toString(), "학점 기록", JOptionPane.INFORMATION_MESSAGE);
        });

        northPanel.add(subjectLabel);
        northPanel.add(subjectField);
        northPanel.add(scoreField);
        northPanel.add(addButton);
        northPanel.add(deleteButton);
        northPanel.add(historyButton); 

        add(northPanel, BorderLayout.NORTH);
    }

    /**
     * CenterPanel
     * 
     * 학점 계산 및 출력 버튼이 포함된 중앙 패널을 초기화.
     */
    void CenterPanel() {
        centerPanel = new JPanel();
        scoreLabel = new JLabel("학점: ");
        calculateButton = new JButton("계산");
        result = new JButton("결과 출력");

        centerPanel.add(scoreLabel);
        centerPanel.add(scoreField);
        centerPanel.add(calculateButton);
        centerPanel.add(result);

        ActionListener le2 = e1 -> {
            if (e1.getSource() == result) {

                if (!subjectMap.isEmpty()) {

                    JOptionPane.showMessageDialog(this, "학점 점수가 출력 되었습니다.", "출력 완료", JOptionPane.WARNING_MESSAGE);

                    try (BufferedWriter br = new BufferedWriter(
                            new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8"))) { 

                        br.write("당신의 학점은 : " + String.format("%.1f", hak1) + "점 입니다.");

                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                } else
                    JOptionPane.showMessageDialog(this, "출력할 항목이 없습니다.", "출력 오류", JOptionPane.WARNING_MESSAGE);

            }

        };

        ActionListener le1 = e -> {

            if (e.getSource() == calculateButton) {

                hak1 = 0;
                String[] gradesArray = subjectMap.values().toArray(new String[0]); // value값을 배열에 넣어줌

                if (subjectMap.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "계산할 과목과 학점이 없습니다.", "계산 오류", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                for (int i = 0; i < gradesArray.length; i++) {

                    if (gradesArray[i].equals("A+")) {
                        hak1 += 4.5;
                    } else if (gradesArray[i].equals("A0")) {
                        hak1 += 4.0;

                    } else if (gradesArray[i].equals("A-")) {
                        hak1 += 3.7;

                    } else if (gradesArray[i].equals("B+")) {
                        hak1 += 3.5;

                    } else if (gradesArray[i].equals("B0")) {
                        hak1 += 3.0;

                    } else if (gradesArray[i].equals("B-")) {
                        hak1 += 3.3;

                    } else if (gradesArray[i].equals("C+")) {
                        hak1 += 2.5;

                    } else if (gradesArray[i].equals("C0")) {
                        hak1 += 2.0;

                    } else if (gradesArray[i].equals("C-")) {
                        hak1 += 1.7;

                    } else if (gradesArray[i].equals("D+")) {
                        hak1 += 1.5;

                    } else if (gradesArray[i].equals("D")) {
                        hak1 += 1.0;

                    } else if (gradesArray[i].equals("D-")) {
                        hak1 += 0.7;

                    } else if (gradesArray[i].equals("F")) {
                        hak1 += 0;

                    }

                }
                hak1 /= subjectMap.size();

                if ((double) hak1 > 4) {
                    JOptionPane.showMessageDialog(this, "당신의 학점은 : " + String.format("%.1f", hak1) + "점 입니다.", "축하합니다",
                            JOptionPane.WARNING_MESSAGE);
                } else if ((double) hak1 > 3) {
                    JOptionPane.showMessageDialog(this, "당신의 학점은 : " + String.format("%.1f", hak1) + "점 입니다.", "계산 완료",
                            JOptionPane.WARNING_MESSAGE);
                } else if ((double) hak1 > 2) {
                    JOptionPane.showMessageDialog(this, "당신의 학점은 : " + String.format("%.1f", hak1) + "점 입니다.",
                            "아..분발하셔야 해요..", JOptionPane.WARNING_MESSAGE);

                }

            }

        };

        calculateButton.addActionListener(le1); // 계산 버튼을 누르면 연산시작
        result.addActionListener(le2);

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * SouthPanel
     * 
     * 입력된 과목 및 학점을 표시하는 테이블을 초기화.
     */
    void SouthPanel() {
        southPanel = new JPanel(new BorderLayout());

        tableModel = new DefaultTableModel(new String[] { "과목 이름", "학점" }, 0);
        table = new JTable(tableModel);
        tableScroll = new JScrollPane(table);

        southPanel.add(tableScroll);
        add(southPanel, BorderLayout.SOUTH);
    }

    /**
     * updateTable
     * 
     * 과목 및 학점 데이터를 테이블에 업데이트.
     */
    void updateTable() {
        tableModel.setRowCount(0);
        for (Map.Entry<String, String> entry : subjectMap.entrySet()) {
            tableModel.addRow(new Object[] { entry.getKey(), entry.getValue() });
        }
    }

    /**
     * isValidGrade
     * 
     * 입력된 학점이 유효한지 확인.
     * 
     * @param grade 학점 문자열
     * @return 유효한 학점 여부
     */
    boolean isValidGrade(String grade) {
        return grade.matches("A\\+|A0|A-|B\\+|B0|B-|C\\+|C0|C-|D\\+|D|D-|F");
    }

    /**
     * main 메서드
     * 
     * 프로그램 실행을 위한 진입.
     */
    public static void main(String[] args) {
        new ChiMal_GwaJe();
    }
}
