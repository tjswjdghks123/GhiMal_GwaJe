<h1><img src="./docs/banner.svg" width="100%" alt="학점 계산기" /></h1>

과목과 학점을 입력하면 평균 학점을 계산해 주는 Java Swing 프로그램입니다. 2024년 2학기 자바프로그래밍 기말 과제로 만들었습니다.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![Swing](https://img.shields.io/badge/Swing-352847?style=flat-square)

## ✨ 기능

- 과목과 학점을 추가하고 삭제하기 (중복 과목과 잘못된 학점은 입력 단계에서 안내)
- 입력한 과목의 평균 학점 계산
- 추가하고 삭제한 내역 보기
- 계산 결과를 파일로 저장

## 🚀 실행

```bash
javac -encoding UTF-8 -d out ChiMal_GwaJe.java
java -cp out vaa.ChiMal_GwaJe
```

결과를 파일로 저장하려면 먼저 `ChiMal_GwaJe.java`의 `outputFile` 경로를 자신의 PC에 맞게 바꿔 주세요.

## 🧩 구조

| 메서드 | 역할 |
| :--- | :--- |
| `NorthPanel()` | 과목 입력, 추가·삭제·기록 버튼 |
| `CenterPanel()` | 학점 입력, 평균 계산과 결과 저장 |
| `SouthPanel()` | 입력한 과목을 보여주는 표 |
| `isValidGrade()` | 입력한 학점이 올바른지 검사 |

![클래스 다이어그램](https://github.com/user-attachments/assets/66477186-a74f-4fda-88f4-b41a40790e3e)

## 📚 더 보기

구상부터 구현까지의 과정과 느낀 점은 [개발 과정](docs/DEVLOG.md)에 있습니다. 코드 작성에 [ChatGPT](https://chatgpt.com/)와 [참고 도서](https://www.yes24.com/Product/Goods/95717011)의 도움을 받았습니다.
