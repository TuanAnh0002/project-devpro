# TÂY LAND — Website bất động sản (Spring Boot + Thymeleaf)

Project Spring Boot **độc lập, mới hoàn toàn** — mở lên chạy được ngay, không phụ
thuộc vào project Java học trước đó. Gồm 3 trang: trang chủ, danh sách tin đăng,
chi tiết bất động sản — dùng chung fragment header/footer/card, dữ liệu lấy từ
MySQL qua Spring Data JPA, có sẵn dữ liệu mẫu để chạy demo ngay.

## 0. Yêu cầu môi trường

- Java 21 (JDK, không phải chỉ JRE — kiểm tra bằng lệnh `javac -version`)
- Maven 3.9+ (hoặc dùng `mvnw` nếu có internet để tải wrapper)
- MySQL 8 đang chạy ở máy (hoặc Docker)
- Eclipse / IntelliJ / VS Code — project chuẩn Maven nên IDE nào cũng mở được

## 1. Chạy lần đầu

1. **Tạo database rỗng**, tên tuỳ ý, ví dụ:
   ```sql
   CREATE DATABASE tayland_realestate CHARACTER SET utf8mb4;
   ```
2. Mở `src/main/resources/application.yml`, sửa 2 dòng cho khớp MySQL máy anh:
   ```yaml
   username: root
   password: your_password_here
   ```
3. Chạy ứng dụng — chọn 1 trong 2 cách:
   - **Dòng lệnh**: `mvn spring-boot:run` tại thư mục gốc project
   - **Eclipse/IntelliJ**: import project dạng "Existing Maven Project", sau đó
     chạy `RealEstateApplication.java` (chuột phải > Run As > Java Application)
4. Hibernate tự tạo bảng (`ddl-auto: update`), `DataSeeder` tự chèn dữ liệu mẫu
   (đúng tên các dự án anh đang bán: Vinhomes Smart City, Splendora...) vào lần
   chạy đầu tiên khi bảng `property` đang rỗng.
5. Mở trình duyệt: **http://localhost:9090/**

Nếu port 9090 đang bị chiếm, đổi `server.port` trong `application.yml`.

## 2. Cấu trúc project

```
tayland-realestate/
├── pom.xml                        Khai báo dependency (Web, Thymeleaf, JPA, MySQL...)
├── .gitignore
├── src/main/java/vn/tayland/realestate/
│   ├── RealEstateApplication.java    Class main — chạy file này để khởi động
│   ├── entity/
│   │   ├── Property.java        Tin đăng BĐS
│   │   ├── Project.java         Dự án nguồn (Vinhomes Smart City, Splendora...)
│   │   ├── Agent.java           Môi giới
│   │   └── NewsArticle.java     Tin tức thị trường
│   ├── repository/               4 interface Spring Data JPA tương ứng
│   ├── controller/
│   │   ├── HomeController.java       GET /
│   │   └── PropertyController.java   GET /nha-dat-ban, GET /nha-dat-ban/{slug}
│   └── config/
│       └── DataSeeder.java       Tự sinh dữ liệu mẫu khi bảng property rỗng
│
├── src/test/java/vn/tayland/realestate/
│   └── RealEstateApplicationTests.java   Test khởi động context (mvn test)
│
└── src/main/resources/
    ├── application.yml           Cấu hình DB, port (đổi username/password DB)
    ├── templates/
    │   ├── fragments/
    │   │   ├── head.html            <head> dùng chung (font, css, title động)
    │   │   ├── header.html          Header + menu, tham số active để tô đậm mục đang chọn
    │   │   ├── footer.html          Footer
    │   │   ├── property-card.html   1 thẻ tin đăng — DÙNG LẠI ở cả 3 trang
    │   │   └── project-card.html    1 thẻ dự án
    │   ├── index.html                Trang chủ
    │   └── property/
    │       ├── list.html             Trang danh sách
    │       └── detail.html           Trang chi tiết
    └── static/
        ├── css/style.css             Toàn bộ CSS (gộp từ 3 file HTML cũ, không còn lặp)
        └── js/
            ├── common.js             Lưu tin + hiện số điện thoại — DÙNG CHUNG mọi trang
            ├── promo-hero.js         Carousel banner khuyến mãi — chỉ trang chủ
            ├── property-interactions.js  Hover tin nổi bật, tab bán/thuê — chỉ trang chủ
            ├── listing-page.js       Dropdown lọc, sidebar, cuộn chip — chỉ trang danh sách
            └── detail-gallery.js     Gallery ảnh lớn — chỉ trang chi tiết
```

**Lưu ý về vị trí file khi giải nén**: `pom.xml` và `RealEstateApplication.java`
phải nằm đúng cấp như trên (`pom.xml` ở thư mục gốc, không nằm trong `src/`).
Khi import vào Eclipse/IntelliJ, trỏ vào **thư mục chứa `pom.xml`**, không trỏ
vào thư mục `src`.

## 3. Import vào Eclipse (vì anh đang quen dùng Eclipse cho project javaweb35)

1. File > Import > Maven > Existing Maven Projects
2. Browse tới thư mục `tayland-realestate` (thư mục chứa `pom.xml`) > Finish
3. Eclipse tự tải dependency về (cần internet lần đầu, hơi lâu vì tải nhiều thư viện)
4. Chuột phải vào `RealEstateApplication.java` > Run As > Java Application
5. Log hiện `TÂY LAND đã chạy tại: http://localhost:9090/` là thành công

Nếu Eclipse báo lỗi thiếu Maven, cài thêm plugin **m2e** (Help > Eclipse
Marketplace > tìm "Maven Integration for Eclipse").


## 4. Cách fragment + th:each hoạt động (giải thích nhanh)

**Header/footer dùng chung** — mỗi trang chỉ cần 1 dòng thay vì copy cả trăm dòng HTML:
```html
<div th:replace="~{fragments/header :: header(active='ban')}"></div>
...
<div th:replace="~{fragments/footer :: footer}"></div>
```
Tham số `active='ban'` quyết định mục menu nào được tô đậm (xem `header.html`,
so sánh `active == 'ban'`). Đổi sang `'thue'`, `'duan'`... khi làm các trang khác.

**Card BĐS lặp qua danh sách** — thay vì hard-code 9 card như bản HTML cũ:
```html
<div class="prop-grid">
  <div th:each="p : ${properties}" th:replace="~{fragments/property-card :: card(${p})}"></div>
</div>
```
`${properties}` là `List<Property>` Controller đưa vào `Model`. Thêm/bớt bao
nhiêu tin trong DB, giao diện tự cập nhật — không phải sửa HTML.

## 5. Những chỗ còn là TODO (đánh dấu sẵn trong code bằng comment `TODO`)

Đây là bản khung chạy được ngay, nhưng còn vài chỗ cố tình để đơn giản, anh cần
làm tiếp khi lên thật:

| Việc cần làm | Ở đâu |
|---|---|
| Bộ lọc (loại hình, khoảng giá, diện tích, khu vực) hiện chỉ đổi giao diện, chưa lọc dữ liệu thật | `listing-page.js`, cần nối vào `PropertyController.list()` |
| Toggle "Cho thuê" ở trang chủ chưa đổi dữ liệu | `property-interactions.js` |
| Ảnh gallery trang chi tiết đang dùng lặp 1 ảnh — cần bảng `property_image` (1-n ảnh/tin) | `Property.java`, `property/detail.html` |
| Nút "Lưu tin"/"Hiện số" mới đổi UI, chưa gọi API lưu xuống DB | `common.js` (đã ghi chú `// TODO: gọi API...`) |
| Trang `/du-an/{slug}` (chi tiết dự án) chưa có Controller/template | Làm tương tự `PropertyController` + `property/detail.html` |
| Đăng nhập/đăng ký, `session.currentUser` trong `header.html` | Cần nối Spring Security thật (project đã có sẵn BCrypt/UserDetailsService) |

## 6. Nếu sau này muốn gộp chung với project học Java cũ (`vn.devpro.javaweb35`)

Không bắt buộc — 2 project chạy độc lập, không ảnh hưởng nhau. Nếu sau này muốn
gộp thành 1 project duy nhất, cách làm là copy từng thư mục `entity/`,
`repository/`, `controller/`, `config/`, `templates/`, `static/` từ project này
sang, rồi đổi package `vn.tayland.realestate` thành package của project kia
bằng "Refactor > Rename" trong Eclipse. Việc này để sau, không cần làm ngay.
