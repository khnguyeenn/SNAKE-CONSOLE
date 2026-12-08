# Snake Console - Java

Tro choi Ran san moi co dien chay tren Console, viet bang Java 17. Du an tham khao `Console-Snake-master` duoc viet bang C++/ncurses; du an nay giu mot so y tuong ve HUD, tang do kho, bang diem va choi lai, nhung trien khai rieng bang Java. Khong dung am thanh hoac thu vien am thanh.

## Yeu cau

- Windows 10/11, Windows Terminal hoac Console thong thuong.
- JDK 17 tro len; `java` va `javac` phai co trong PATH.
- Chay bang `run.bat` de dung phim truc tiep khong can Enter. Launcher dung PowerShell tich hop san cua Windows lam cau noi phim vao chuong trinh Java.

## Chay tro choi

Mo thu muc du an roi bam dup `run.bat`, hoac mo PowerShell tai thu muc nay va chay:

```powershell
.\run.bat
```

Moi lan nhan WASD hoac phim mui ten, huong ran duoc gui ngay, khong can nhan Enter. Phim `Q` dung van; tai man hinh ket thuc, nhan `Y` de choi lai hoac `N` de thoat. Khong can cai thu vien ngoai.

`run.ps1` bien dich cac lop Java vao `out` roi khoi chay tro choi. Vi Console Java chuan tren Windows doc dau vao theo tung dong, launcher dung `Console.ReadKey()` trong PowerShell de nhan phim ngay va chuyen tung phim hop le sang luong nhap cua Java. Neu chay lop Java truc tiep thay vi qua launcher, dau vao co the lai yeu cau Enter.

## Cach choi

- Ban choi co 32 cot x 18 hang. `@` la dau ran, `o` la than ran va `*` la thuc an.
- Ran tu di chuyen; moi thuc an cong 10 diem va lam ran dai them mot o.
- Moi 5 thuc an (50 diem) tang mot cap do va tang toc do, voi gioi han toc do toi thieu.
- Thuc an xuat hien ngau nhien tren o trong, khong trung voi than ran. Khong the quay nguoc truc tiep vao than.
- Va vao tuong hoac than se ket thuc van. Diem cuoi va ba diem cao nhat duoc hien thi sau van.
- Diem duoc luu trong `scores.txt` tai thu muc du an; tep duoc tao tu dong khi co diem duong.

## Cau truc ma nguon

```text
src/main/java/vn/edu/epu/snake/
|-- Direction.java       # Huong di chuyen va phan tich lenh WASD
|-- GameState.java       # Ran, ban hai chieu, thuc an, diem, cap do, va cham
|-- ConsoleInput.java    # Nhan lenh tu luong nhap Java
|-- ConsoleRenderer.java # HUD, ban choi, huong dan va bang diem
|-- ScoreBoard.java      # Doc/luu ba diem cao nhat vao scores.txt
`-- SnakeGame.java       # Vong lap, ket thuc van va choi lai
run.bat                  # Launcher Windows
run.ps1                  # Bien dich va cau noi nhan phim tuc thoi
```

## Da thuc hien

- To chuc trang thai game, nhap lenh, hien thi va bang diem thanh cac lop rieng.
- Dung `LinkedList<Point>`, mang hai chieu `char[][]`, `Random`, vong lap `while` va `Thread.sleep()`.
- Them HUD gom diem, cap do, nhip di chuyen va thanh tich; toc do tang sau moi 5 thuc an.
- Them luu bang diem ba vi tri va lua chon choi lai.
- Chuyen dieu khien sang phim tuc thoi bang cau noi PowerShell: ho tro W/A/S/D va phim mui ten, khong can Enter; Q/Y/N cung nhan ngay.
- Khong them am thanh, ma phat am thanh hoac thu vien ngoai.
- Cap nhat huong dan chay va trang thai kiem chung tai day.

## Kiem chung va viec con can lam

- Da bien dich ma nguon voi `javac --release 17`; thu dieu khien W, Q va N truc tiep trong phien Console ma khong nhan Enter, bao gom doi huong khi game dang chay va thoat khoi man hinh ket thuc.
- Chua xac nhan rieng tung phim mui ten trong mot cua so Windows Terminal thuc te.
- Can kiem tra thu cong mot van day du: an moi, tang chieu dai/diem/toc do, va tuong, tu va cham, luu diem va choi lai.
- Neu man hinh khong xoa dung cach, chay trong Windows Terminal co ho tro ma ANSI.

README duoc cap nhat cung voi thay doi san pham. Trang thai kiem chung duoc ghi ro de khong mo ta chuc nang chua duoc thu truc tiep la da xac nhan.

### Kiem tra bo sung ngay 26-11-2026

- Da chay `run.bat`: launcher bien dich va mo duoc game; ran tu di chuyen, va cham tuong ket thuc van, diem cuoi va menu choi lai hien thi.
- Da nhan `N` de thoat menu ma khong can Enter.
- Chua ghi nhan minh chung cho ca an moi, doi huong, choi lai `Y`, va cac phim mui ten trong Windows Terminal; can bo sung anh/video chay thuc te.

## Ghi chu bo sung theo review

- scores.txt duoc doc/ghi theo thu muc lam viec hien tai; 
un.ps1 chuyen thu muc ve thu muc du an truoc khi chay. Neu chay tu IDE, tep diem co the duoc tao o working directory do IDE cau hinh.
- Ma nguon hien tai van dung LinkedList<Point>; cac vong lap truy cap theo chi so trong 	ick() va 
ebuildBoard() co the thanh O(n^2) khi ran dai. Day la han che da ghi nhan, chua chuyen sang 
ecord Cell/iterator.
- Chua co pom.xml/Gradle va chua co bo test don vi JUnit. Dung 
un.bat/
un.ps1 de bien dich bang javac --release 17.
- Review phat hien cac lenh cu co the con trong hang doi khi game over; game hien xoa lenh cho truoc man hinh hoi choi lai. Cac ca kiem thu moi can duoc chay lai truoc khi ghi nhan Dat.

*LƯU Ý: KHÔNG CĂN CHỈNH ĐƯỢC LỀ, THIẾU CODE PHẦN ĐÓ, NẾU CÓ ĐỌC ĐƯỢC THÌ NHỚ SỬA, MAY CODE OK, CHẠY OK NÊN ĐƯỢC 8 ĐIỂM, NHỚ SỬA, NHỚ HỌC CODE, BỔ CODE RA MÀ HỌC, CHO T XIN 1 SAO NHÉ*

