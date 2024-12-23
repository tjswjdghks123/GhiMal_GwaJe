# GhiMal_GwaJe_Project
## 기말고사 (학점 계산기)

  이번 기말고사의 과제로 저희학교에 도움이 될 만한 것을 고민하는 중 학점 계산기를 구현하기로 생각했습니다.

   [참고자료](https://www.yes24.com/Product/Goods/95717011)
  [참고사이트](https://chatgpt.com/)
  그 외 다양한 블로그들
## 1. 개요
   * 학점 계산기
   
# 1.1 목적
   * 학생들의 학점을 쉽게 계산하고 이용하기 위해 고안

# 1.2 대상
   * 학점을 관리하고 계산하고 싶은 학생들을 위해
 
# 2.1 중요성
   * 자신들의 수강했던 과목과 학점을 확인함으로 효율적인 관리가 가능
 
# 2.2 필요성
   * 산수로 계산하는 방식에서 벗어날 수 있음
   * 파일을 추출가능해 저장이 가능해 편리
   * 

## 3. 다이어그램 수행 절차

# 3.1 다이어그램
![image](https://github.com/user-attachments/assets/ad5ab915-7674-4e9f-8db3-b66cffc75785)

# 3.2 클래스 다이어그램

![image](https://github.com/user-attachments/assets/66477186-a74f-4fda-88f4-b41a40790e3e)

* 주소를 따로 명시
  https://app.diagrams.net/#Htjswjdghks123%2FGhiMal_GwaJe%2Fmain%2F%EA%B8%B0%EB%A7%90%EA%B3%BC%EC%A0%9C%20%EB%8B%A4%EC%9D%B4%EC%96%B4%EA%B7%B8%EB%9E%A8.drawio#%7B%22pageId%22%3A%22C5RBs43oDa-KdzZeNtuy%22%7D

## 3.3 절차 설명
    * 코드 설명에 앞서 구상을 통해 형태감을 조성하는 과정이 필요하다고 생각

# 3.4 학점 계산기를 만들기 위한 구상
    * 어떤 식으로 구현을 해야하나?
    * 컬렉션 프레임 워크를 2개 입출력 처리를 1개를 사용하여 구현.
    * 테이블과 알림메세지를 사용하는 것을 목표로
    
# 3.5 기능 구현 고크 설명 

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

```java

northPanel = new JPanel();

		subjectLabel = new JLabel("과목 이름: ");
		subjectField = new JTextField(10);
		addButton = new JButton("추가");
		deleteButton = new JButton("삭제");
```
북쪽 판넬을 만들어주고 연산을 시작할 여러 버튼을 추가하고 텍스트 필드를 추가.

이제 이 버튼들의 액션리스너를 부착해 구현시킴.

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

나머지 2개의 방향 메서드들도 이런식으로 구현가능.
이제..





  
