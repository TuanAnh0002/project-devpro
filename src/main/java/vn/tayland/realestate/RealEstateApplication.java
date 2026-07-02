package vn.tayland.realestate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Điểm khởi động ứng dụng.
 * Chạy bằng: mvn spring-boot:run
 * hoặc chạy trực tiếp file này trong Eclipse/IntelliJ (Run As > Java Application).
 */
@SpringBootApplication
public class RealEstateApplication {

    public static void main(String[] args) {
        SpringApplication.run(RealEstateApplication.class, args);
        System.out.println("TÂY LAND đã chạy tại: http://localhost:9090/");
    }
}
