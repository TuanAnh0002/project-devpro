package vn.tayland.realestate.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Môi giới / user trong hệ thống. Dùng chung cho cả ADMIN và AGENT
 * (phân biệt bằng field role) — đơn giản hoá cho quy mô 1 sàn.
 */
@Entity
@Table(name = "agent")
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 20)
    private String phone;

    /** BCrypt hash — KHÔNG lưu plain text */
    @Column(nullable = false)
    private String passwordHash;

    /** ADMIN / AGENT / CUSTOMER */
    @Column(nullable = false, length = 20)
    private String role = "AGENT";

    private String avatarUrl;
    private String title = "Chuyên viên tư vấn TÂY LAND";
    private String licenseNo;

    @Column(name = "joined_date")
    private LocalDate joinedDate;

    // ===== Getter / Setter =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLicenseNo() { return licenseNo; }
    public void setLicenseNo(String licenseNo) { this.licenseNo = licenseNo; }

    public LocalDate getJoinedDate() { return joinedDate; }
    public void setJoinedDate(LocalDate joinedDate) { this.joinedDate = joinedDate; }

    // ===== Field tính sẵn cho view =====

    @Transient
    public String getPhoneMasked() {
        if (phone == null || phone.length() < 4) return phone;
        String digits = phone.replace(" ", "");
        return digits.substring(0, Math.min(7, digits.length())) + " ***";
    }

    @Transient
    public int getYearsJoined() {
        if (joinedDate == null) return 0;
        return LocalDate.now().getYear() - joinedDate.getYear();
    }
}
