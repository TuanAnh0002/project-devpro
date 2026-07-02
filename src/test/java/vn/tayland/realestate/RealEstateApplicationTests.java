package vn.tayland.realestate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Test kiểm tra ứng dụng khởi động được (load đủ Bean, kết nối DB thành công).
 * Chạy: mvn test
 */
@SpringBootTest
class RealEstateApplicationTests {

    @Test
    void contextLoads() {
        // Nếu test này pass nghĩa là Spring Boot đã khởi động thành công:
        // đọc được application.yml, kết nối được MySQL, tạo được các Bean Controller/Repository.
    }
}
