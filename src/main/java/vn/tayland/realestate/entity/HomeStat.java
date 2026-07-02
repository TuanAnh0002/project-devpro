package vn.tayland.realestate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 1 chỉ số thống kê hiển thị ở dải băng trang chủ (vd: "620+ Tin đăng đang hoạt động").
 * Admin sau này chỉ cần sửa dữ liệu trong bảng này (qua trang quản trị hoặc
 * trực tiếp trong MySQL Workbench nếu chưa làm trang Admin) — KHÔNG cần sửa
 * code hay HTML, giao diện tự đọc lại đúng số mới nhất mỗi khi tải trang.
 */
@Entity
@Table(name = "home_stat")
public class HomeStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Số hiển thị lớn, ví dụ: "620+", "12", "8 năm", "98%" — để dạng chữ vì có thể kèm ký hiệu +, %, "năm" */
    @Column(nullable = false, length = 20)
    private String statValue;

    /** Dòng mô tả bên dưới số, ví dụ: "Tin đăng biệt thự / liền kề đang hoạt động" */
    @Column(nullable = false, length = 150)
    private String statLabel;

    /** Thứ tự hiển thị trái sang phải: 1, 2, 3, 4... */
    @Column(nullable = false)
    private Integer sortOrder = 0;

    // ===== Getter / Setter =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatValue() { return statValue; }
    public void setStatValue(String statValue) { this.statValue = statValue; }

    public String getStatLabel() { return statLabel; }
    public void setStatLabel(String statLabel) { this.statLabel = statLabel; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
}