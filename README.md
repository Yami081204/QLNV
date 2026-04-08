# QLNV — Quản lý nhân viên

Ứng dụng desktop **Java Swing** quản lý danh sách nhân viên, kết hợp nhiều **cấu trúc dữ liệu** và **thuật toán sắp xếp** phục vụ mục đích học tập / đồ án.

**Tác giả:** [@Yami081204](https://github.com/Yami081204)

---

## Tính năng

| Nhóm | Chi tiết |
|------|----------|
| **CRUD** | Thêm, xem danh sách, cập nhật, xóa nhân viên (mã, họ tên, lương VND) |
| **Tìm kiếm** | Theo mã ID, theo tên (chuỗi con), theo mức lương (khớp chính xác) |
| **Sắp xếp** | Theo mã / tên / lương — tăng dần hoặc giảm dần |
| **Undo / Redo** | Hoàn tác và làm lại thao tác thêm, xóa, cập nhật |

Giao diện tiếng Việt, định dạng số theo locale `vi-VN`.

---

## Cấu trúc dữ liệu & thuật toán (backend)

- **Danh sách nhân viên:** linked list tùy chỉnh (`EmployeeLinkedList`)
- **Tra cứu theo ID:** cây **AVL** (`AVLTree`)
- **Undo / Redo:** hai **stack** (`EmployeeStack<Action>`)
- **Sắp xếp:** **QuickSort** (theo ID, lương), **MergeSort** (theo tên)

---

## Yêu cầu môi trường

- **JDK 17+** (hoặc JDK tương thích với module IntelliJ của bạn)
- IDE khuyến nghị: **IntelliJ IDEA** (project dạng `.iml`)

---

## Chạy chương trình

### IntelliJ IDEA

1. **File → Open…** và chọn thư mục `QLNV`.
2. Chuột phải `src/main/Main.java` → **Run 'Main.main()'**.

### Dòng lệnh

```bash
cd QLNV
javac -encoding UTF-8 -d out -sourcepath src $(dir /s /b src\*.java)   # Windows CMD
java -cp out main.Main
```

Trên **PowerShell**, có thể biên dịch như sau:

```powershell
cd QLNV
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out -sourcepath src (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out main.Main
```

---

## Cấu trúc thư mục (rút gọn)

```
QLNV/
├── src/
│   ├── main/Main.java              # Điểm vào, cấu hình giao diện Nimbus
│   ├── ui/EmployeeManagementUI.java
│   ├── service/EmployeeService.java
│   ├── model/Employee.java
│   ├── avl/
│   ├── datastructures/
│   └── sort/
├── QLNV.iml
└── README.md
```

---

## Đẩy lên GitHub (gợi ý)

1. Tạo repository mới trên GitHub (ví dụ `QLNV`) trong tài khoản **Yami081204**.
2. Trong thư mục project:

```bash
git init
git add .
git commit -m "Initial commit: QLNV employee management"
git branch -M main
git remote add origin https://github.com/Yami081204/QLNV.git
git push -u origin main
```

*(Thay `QLNV` bằng tên repo bạn đã tạo nếu khác.)*

---

## English summary

**QLNV** is a Java Swing employee management app using a custom linked list, AVL tree for ID lookup, stacks for undo/redo, and QuickSort / MergeSort for ordering. Run `main.Main` after compiling the `src` tree.

---

*Repository intended for educational use.*
