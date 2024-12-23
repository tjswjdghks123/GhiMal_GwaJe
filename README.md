# GhiMal_GwaJe_Project
## 기말고사 (학점 계산기)

  이번 기말고사의 과제로 저희학교에 도움이 될 만한 것을 고민하는 중 학점 계산기를 구현하기로 생각했습니다.

   [참고자료](https://www.yes24.com/Product/Goods/95717011)
  [참고사이트](https://chatgpt.com/)
  그 외 다양한 블로그들
# 1. 개요
## 1.1 목적
   * 학생들의 학점을 쉽게 계산하고 이용하기 위해 고안

## 1.2 대상
   * 학점을 관리하고 계산하고 싶은 학생들을 위해

# 2. 프로그램의 중요성 및 필요성 
##2.1 중요성
   * 자신들의 수강했던 과목과 학점을 확인함으로 효율적인 관리가 가능
 
## 2.2 필요성
   * 산수로 계산하는 방식에서 벗어날 수 있음
   * 파일을 추출가능해 저장이 가능해 편리
     

# 3 다이어그램 수행 절차
## 3.1 다이어그램
![image](https://github.com/user-attachments/assets/ad5ab915-7674-4e9f-8db3-b66cffc75785)

## 3.2 클래스 다이어그램

![image](https://github.com/user-attachments/assets/66477186-a74f-4fda-88f4-b41a40790e3e)

* 주소를 따로 명시
  https://app.diagrams.net/#Htjswjdghks123%2FGhiMal_GwaJe%2Fmain%2F%EA%B8%B0%EB%A7%90%EA%B3%BC%EC%A0%9C%20%EB%8B%A4%EC%9D%B4%EC%96%B4%EA%B7%B8%EB%9E%A8.drawio#%7B%22pageId%22%3A%22C5RBs43oDa-KdzZeNtuy%22%7D

## 3.3 절차 설명
    * 코드 설명에 앞서 구상을 통해 형태감을 조성하는 과정이 필요하다고 생각

## 3.4 학점 계산기를 만들기 위한 구상
    * 어떤 식으로 구현을 해야하나?
    * 컬렉션 프레임 워크를 2개 입출력 처리를 1개를 사용하여 구현.
    * 테이블과 알림메세지를 사용하는 것을 목표로
    
## 3.5 기능 구현 고크 설명 

### 3.6 기초적인 기능 구현 코드
```java
ChiMal_GwaJe() {
		setTitle("기말 과제 (학점 계산기)");
		setSize(400, 540);

		setLayout(new BorderLayout());

		NorthPanel();
		CenterPanel();
		SouthPanel();

		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
	}
```
기초적인 토대를 마련하고 계산기를 3개의 메서드로 구현하기로 구상.

먼저 북쪽레이아웃을 어떻게 할지 고민.
### 3.7 기초적인 기능 구현 코드
```java

northPanel = new JPanel();

		subjectLabel = new JLabel("과목 이름: ");
		subjectField = new JTextField(10);
		addButton = new JButton("추가");
		deleteButton = new JButton("삭제");
```
북쪽 판넬을 만들어주고 연산을 시작할 여러 버튼을 추가하고 텍스트 필드를 추가.

이제 이 버튼들의 액션리스너를 부착해 구현시킴.
### 3.8 추가 버튼 코드

```java
addButton.addActionListener(e -> {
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
				updateTable();
				subjectField.setText("");
				scoreField.setText("");
			} else {
				JOptionPane.showMessageDialog(this, "이미 추가된 과목입니다.", "오류", JOptionPane.WARNING_MESSAGE);
			}
		});
```
먼저 추가 버튼을 누를때..

만약 과목과 성적이 비어있으면? 예외처리를 시작. 모두 입력하라는 메세지가 출력되게 작성

유효하지 않은 성적이면 받은성적을 입력하라는 예외처리도 작성 

해쉬맵에 과목이 포함되어 있으면 이미 추가된 과목이라는 것도 구현하였음.

### 3.9 삭제 시 연산되는 버튼 코드
```java
deleteButton.addActionListener(e -> {
			String subject = subjectField.getText().trim();
			if (subject.isEmpty() || !subjectMap.containsKey(subject)) {
				JOptionPane.showMessageDialog(this, "삭제할 과목 이름을 입력해주십시오.", "오류", JOptionPane.WARNING_MESSAGE);
				return;
			}
			subjectMap.remove(subject);
			updateTable();
			subjectField.setText("");
		});

		northPanel.add(subjectLabel);
		northPanel.add(subjectField);
		northPanel.add(addButton);
		northPanel.add(deleteButton);

		add(northPanel, BorderLayout.NORTH);
```
삭제 버튼을 누를시 구현되는 액션 리스너

삭제할 과목을 과목창에 입력하고 삭제를 입력하면 테이블에 저장되었던 값들을 지워줌 
마지막으로 판넬에 부착시키고 볼더레이아웃 북쪽으로 고정.

### 4.0 기록되어 리스트로 저장되는 버튼 코드
```jaca
  historyButton.addActionListener(e -> {
            StringBuilder log = new StringBuilder("작업 내역:\n");
            for (String record : history) {
                log.append(record).append("\n");
            }
            JOptionPane.showMessageDialog(this, log.toString(), "학점 기록", JOptionPane.INFORMATION_MESSAGE);
        });
```
기록 버튼을 클릭시 나타나는 리스너
컬렉션 리스트를 활용하여 점수와 과목을 리스트에 넣어서 현제 얼마나 진행되었나를 판단할 수 있음.

# 4.1 이제 본격적인 연산 코드 시작
```java
  ActionListener le1 = e -> {

            if (e.getSource() == calculateButton) {

                hak1 = 0;
                String[] gradesArray = subjectMap.values().toArray(new String[0]); // value값을 배열에 넣어줌

                if (subjectMap.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "계산할 과목과 학점이 없습니다.", "계산 오류", JOptionPane.WARNING_MESSAGE);
                    return;
                }
```
### 4.2 계산 버튼 리스너
계산버튼을 클릭시 비어있으면 예외처리를 하는 코드
해쉬맵의 값들을 배열 Array에 넣어줌

### 4.3 연산 코드 

```java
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
```
반복문을 사용하여 연산하고 조건문을 활용하여 알파벳인 학점이 들어왔을때 점수 변환.

### 4.4 계산 결과 출력 코드

```java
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
```
학점이 4를 넘으면 축하, 3이면 , 계산 완료, 2이면 분발이라는 예외처리 명령을 실행.

### 4.5 테이블에 추가하는 코드와 학점 코드
```java
  void updateTable() {
        tableModel.setRowCount(0);
        for (Map.Entry<String, String> entry : subjectMap.entrySet()) {
            tableModel.addRow(new Object[] { entry.getKey(), entry.getValue() });
        }
    }

    boolean isValidGrade(String grade) {
        return grade.matches("A\\+|A0|A-|B\\+|B0|B-|C\\+|C0|C-|D\\+|D|D-|F");
    }
```
테이블에 해쉬맵을 for each문을 활용하여 전체값을 순회해서 넣어주고 테이블에 추가하는 메서드
아래는 문자열 성적에 matches메서드를 활용하여 값을 넣어줌

# 기말 과제를 마치며...(느낀점)

원래는 바로 1학기때 배운곳을 바로 뒤로 나가는 듯하여 걱정을 많이 했었다. 왜냐하면 1학기 성적이 열심히는 했지만 만족스럽지 못했기 때문입니다.
하지만 GUI라는 것을 새롭게 배우면서 기억하지 못하던 코드를 잡아내고 심지어 만드는 재미도 있어서 떨어졌던 흥미가 다시 생겨 정말 만족스러운 기간이였습니다.
교수님이 바뀌더라도 저는 교수님의 수업이 매우 좋았으며,,(노래를 틀어주시는 것이 더욱.,) 원래 수업할때에는 마음이 조급해지지 않습니까. 모르는 부분을 배워니까.
하지만 교수님은 시간을 넉넉하게 주시고 모든 질문에 따듯하고 열정적으로 답변해주시는 모습에 계속해서 교수님께 배워보고 싶다는 생각을 했습니다. 
정말 빈말이 아닙니다. 자바수업이 싫고 중요한 전공이긴하지만 들어야하는 과목아라고 1학기를 마치며 생각했습니다. 하지만 자바프로그래밍 2학기 수업은 이 알고리즘을
부숴버린 듯한 느낌을 받았습니다. 기말과제가 교수님이 보기엔 만족스럽지 못하고 형편없는 실력이지만.. 수업을 들으면서 정말 많은 것을 알아가고 좋았습니다. 제가 코딩때문에
밤늦게 까지 강의실을 비우지 않은 것도 정말 놀라웠습니다. 원래 1학기때는 너무 가고싶어서 안달이 났었습니다. 과거의 저를 반성하며, 느낀점을 마침니다. 언제 한 번 상담신청
하고 싶습니다. 교수님 제가 잘못들은 걸 수도 있지만 인지소 수업이 마지막이라고 알고 있는데 남아주셨으면 합니다. 덕분에 겁을 먹지않고 군복학후 자바과목을 마무리합니다. 좋은
하루 되시고 정말 감사드립니다. 수고하셨습니다.










  
