package vn.tayland.realestate.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Tin đăng bất động sản (biệt thự, liền kề, shophouse...).
 * Các field "*Text" (priceText, priceFromText...) là chuỗi đã format sẵn để
 * hiển thị trực tiếp ra view (ví dụ "18,5 tỷ") — tính từ price khi lưu/đọc,
 * tránh phải format bằng Thymeleaf trong template.
 */
@Entity
@Table(name = "property")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Dùng cho URL: /nha-dat-ban/{slug} */
    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(nullable = false, length = 255)
    private String title;

    /** BIET_THU, LIEN_KE, SHOPHOUSE, DAT_NEN, NHA_MAT_PHO, CHUNG_CU */
    @Column(name = "property_type", nullable = false, length = 30)
    private String propertyType;

    /** BAN / CHO_THUE */
    @Column(name = "transaction_type", nullable = false, length = 20)
    private String transactionType;

    @Column(precision = 15, scale = 1)
    private BigDecimal price;

    /** Diện tích, đơn vị m² */
    private Double area;

    private Integer bedrooms;
    private Integer bathrooms;
    private Integer floors;

    /** Đông, Tây, Nam, Bắc, Đông Nam... */
    private String direction;

    /** Sổ đỏ / Sổ hồng, Hợp đồng mua bán... */
    @Column(name = "legal_status")
    private String legalStatus;

    /** Đầy đủ / Cơ bản / Không nội thất */
    private String furniture;

    private String district;
    private String city = "Hà Nội";
    private String addressDetail;

    @Column(columnDefinition = "TEXT")
    private String description;

    /** Ảnh đại diện (thumbnail dùng cho card) */
    @Column(name = "thumbnail_url", length = 500)
    private String imageUrl;

    /** VIP / MỚI / null (không gắn nhãn) */
    private String tag;

    /** ACTIVE / SOLD / HIDDEN */
    private String status = "ACTIVE";

    private Integer viewCount = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    // ===== Getter / Setter =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Double getArea() { return area; }
    public void setArea(Double area) { this.area = area; }

    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }

    public Integer getBathrooms() { return bathrooms; }
    public void setBathrooms(Integer bathrooms) { this.bathrooms = bathrooms; }

    public Integer getFloors() { return floors; }
    public void setFloors(Integer floors) { this.floors = floors; }

    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }

    public String getLegalStatus() { return legalStatus; }
    public void setLegalStatus(String legalStatus) { this.legalStatus = legalStatus; }

    public String getFurniture() { return furniture; }
    public void setFurniture(String furniture) { this.furniture = furniture; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddressDetail() { return addressDetail; }
    public void setAddressDetail(String addressDetail) { this.addressDetail = addressDetail; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }

    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }

    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

    // ===== Các field "*Text" tính sẵn cho view — KHÔNG map cột DB =====

    @Transient
    public String getPriceText() {
        if (price == null) return "Thoả thuận";
        double ty = price.doubleValue() / 1_000_000_000.0;
        return formatVnNumber(ty) + " tỷ";
    }

    @Transient
    public String getAgentPhone() {
        return agent != null ? agent.getPhone() : "0912 345 678";
    }

    private static String formatVnNumber(double value) {
        // 18.5 -> "18,5" ; 22.0 -> "22"
        if (value == Math.floor(value)) {
            return String.valueOf((long) value);
        }
        return String.format("%.1f", value).replace('.', ',');
    }
}
