# JUnit Coverage Assignment

## 1. Mục tiêu

Xây dựng một chương trình Java có:

- Ít nhất một vòng lặp.
- Ít nhất một lệnh rẽ nhánh.
- Có thể chạy độc lập để kiểm tra hoạt động của chương trình.

Sau đó sử dụng JUnit để thiết kế các ca kiểm thử theo hai tiêu chí:

1. **Statement Coverage** – bao phủ tất cả các lệnh của chương trình.
2. **Path Coverage** – bao phủ tất cả các đường đi cần thiết trong chương trình.

## 2. Chương trình được kiểm thử

File chính: `src/GradeClassifier.java`

Chương trình `GradeClassifier` gồm hai phương thức:

### `classify(int score)`

Phân loại điểm:

| Khoảng điểm | Kết quả |
|---|---|
| `< 0` hoặc `> 100` | `INVALID` |
| `90 - 100` | `A` |
| `80 - 89` | `B` |
| `70 - 79` | `C` |
| `60 - 69` | `D` |
| `0 - 59` | `F` |

Phương thức này sử dụng nhiều lệnh `if / else if / else`.

### `countPass(int[] scores)`

Duyệt danh sách điểm bằng vòng lặp `for` và đếm số sinh viên đạt từ loại `D` trở lên.

Phương thức này có:

- Vòng lặp `for`.
- Điều kiện `if`.
- Các phép kiểm tra kết quả phân loại.

## 3. Công nghệ

- Java 17+
- Maven
- JUnit 5
- Maven Surefire Plugin

## 4. Cấu trúc chính

```text
JVCORE-Finally/
├── pom.xml
├── README.md
└── src/
    ├── GradeClassifier.java
    └── test/
        └── java/
            ├── GradeClassifierStatementCoverageTest.java
            └── GradeClassifierPathCoverageTest.java
```

## 5. Issue 1 – Statement Coverage

**Issue:** [Viết ca kiểm thử JUnit bao phủ tất cả các lệnh](https://github.com/xuandai19/JVCORE-Finally/issues/1)

Yêu cầu kiểm thử:

- Điểm không hợp lệ nhỏ hơn 0.
- Điểm không hợp lệ lớn hơn 100.
- Điểm loại A.
- Điểm loại B.
- Điểm loại C.
- Điểm loại D.
- Điểm loại F.
- Trường hợp vòng lặp có nhiều phần tử.
- Trường hợp mảng rỗng để kiểm tra đường thực thi không vào vòng lặp.

Test tương ứng:

`src/test/java/GradeClassifierStatementCoverageTest.java`

Issue đã được giải quyết và đóng sau khi thêm các ca kiểm thử.

## 6. Issue 2 – Path Coverage

**Issue:** [Viết ca kiểm thử JUnit bao phủ tất cả các đường đi](https://github.com/xuandai19/JVCORE-Finally/issues/2)

Các đường đi được xem xét gồm:

- Điểm không hợp lệ.
- Đường đi loại A.
- Đường đi loại B.
- Đường đi loại C.
- Đường đi loại D.
- Đường đi loại F.
- Vòng lặp không thực hiện lần nào.
- Vòng lặp thực hiện một lần.
- Vòng lặp thực hiện nhiều lần.
- Vòng lặp có cả phần tử đạt và không đạt.

Test tương ứng:

`src/test/java/GradeClassifierPathCoverageTest.java`

Issue đã được giải quyết và đóng.

## 7. Chạy chương trình

Nếu sử dụng Maven, chạy:

```bash
mvn compile
```

Sau đó có thể chạy chương trình Java theo cấu hình IDE hoặc biên dịch trực tiếp.

## 8. Chạy JUnit Test

Chạy toàn bộ test bằng:

```bash
mvn test
```

Nếu tất cả test thành công, Maven sẽ kết thúc với trạng thái:

```text
BUILD SUCCESS
```

## 9. Lịch sử commit chính

| Nội dung | Commit |
|---|---|
| Thêm chương trình có vòng lặp và rẽ nhánh | `9ef7ac0ecebff24aaee7e83c0cc68b878a1117e9` |
| Hoàn thành Statement Coverage | `c5e3725cf2602888c4bd7c3147ca3fcd2335d79d` |
| Hoàn thành Path Coverage | `b3c25b7d54192c06f8c302a495f54384f33e2518` |
| Cấu hình Maven/JUnit | `d051476fa7e3fd36710ffdc3a531dc8f687a1c94` |
| Thêm README | commit hiện tại |

## 10. Kết luận

Bài thực hành minh họa quy trình:

**Viết chương trình → Commit lên GitHub → Tạo Issue Statement Coverage → Viết JUnit → Commit → Đóng Issue → Tạo Issue Path Coverage → Viết JUnit → Commit → Đóng Issue.**
