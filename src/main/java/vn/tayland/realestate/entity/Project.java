package vn.tayland.realestate.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * Dự án bất động sản nguồn (Vinhomes Smart City, Splendora...).
 * Một Project có nhiều Property (các căn đang rao bán trong dự án đó).
 */
@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(nullable = false, length = 255)
    private String name;

    private String developer;
    private String district;
    private String city = "Hà Nội";

    /** Đang mở bán / Đang cập nhật / Đã bàn giao */
    private String status;

    private Double priceFrom;
    private Double priceTo;
    private Double scaleHa;

    @Column(name = "thumbnail_url", length = 500)
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String masterPlanDescription;

    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    private List<Property> properties;

    // ===== Getter / Setter =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDeveloper() { return developer; }
    public void setDeveloper(String developer) { this.developer = developer; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getPriceFrom() { return priceFrom; }
    public void setPriceFrom(Double priceFrom) { this.priceFrom = priceFrom; }

    public Double getPriceTo() { return priceTo; }
    public void setPriceTo(Double priceTo) { this.priceTo = priceTo; }

    public Double getScaleHa() { return scaleHa; }
    public void setScaleHa(Double scaleHa) { this.scaleHa = scaleHa; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getMasterPlanDescription() { return masterPlanDescription; }
    public void setMasterPlanDescription(String masterPlanDescription) { this.masterPlanDescription = masterPlanDescription; }

    public List<Property> getProperties() { return properties; }
    public void setProperties(List<Property> properties) { this.properties = properties; }

    // ===== Field tính sẵn cho view =====

    @Transient
    public boolean isStatusOpen() {
        return "Đang mở bán".equals(status);
    }

    @Transient
    public String getPriceFromText() {
        return priceFrom == null ? "Thoả thuận" : Math.round(priceFrom) + " triệu/m²";
    }

    @Transient
    public String getScaleText() {
        return scaleHa == null ? "-" : scaleHa + " ha";
    }

    @Transient
    public String getUnitsForSaleText() {
        return properties == null ? "0 căn" : properties.size() + " căn";
    }
}
