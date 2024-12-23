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

public class ChiMal_GwaJe extends JFrame {

    JPanel northPanel, centerPanel, southPanel;
    JLabel subjectLabel, scoreLabel;
    JTextField subjectField, scoreField;
    JButton addButton, deleteButton, calculateButton, result, historyButton;
    DefaultTableModel tableModel;
    JTable table;
    JScrollPane tableScroll;
    double hak1; // 학점 연산하는 변수
    String subject;
    String grade;
    String outputFile = "C:/Users/s9222/OneDrive/바탕 화면/yourScore.csv";

    HashMap<String, String> subjectMap = new HashMap<>();
    List<String> history = new ArrayList<>();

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
        northPanel.add(historyButton); // 히스토리 보기 버튼 추가

        add(northPanel, BorderLayout.NORTH);
    }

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
							new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8"))) { // 성적을 출력시키는 입출력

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

				hak1 = 0; // 학점을 담을 변수
				String hak2;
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

    void SouthPanel() {
        southPanel = new JPanel(new BorderLayout());

        tableModel = new DefaultTableModel(new String[] { "과목 이름", "학점" }, 0);
        table = new JTable(tableModel);
        tableScroll = new JScrollPane(table);

        southPanel.add(tableScroll);
        add(southPanel, BorderLayout.SOUTH);
    }

    void updateTable() {
        tableModel.setRowCount(0);
        for (Map.Entry<String, String> entry : subjectMap.entrySet()) {
            tableModel.addRow(new Object[] { entry.getKey(), entry.getValue() });
        }
    }

    boolean isValidGrade(String grade) {
        return grade.matches("A\\+|A0|A-|B\\+|B0|B-|C\\+|C0|C-|D\\+|D|D-|F");
    }

    public static void main(String[] args) {
        new ChiMal_GwaJe();
    }
}


