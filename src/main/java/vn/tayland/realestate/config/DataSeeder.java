package vn.tayland.realestate.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import vn.tayland.realestate.entity.Agent;
import vn.tayland.realestate.entity.NewsArticle;
import vn.tayland.realestate.entity.Project;
import vn.tayland.realestate.entity.Property;
import vn.tayland.realestate.repository.AgentRepository;
import vn.tayland.realestate.repository.NewsArticleRepository;
import vn.tayland.realestate.repository.ProjectRepository;
import vn.tayland.realestate.repository.PropertyRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Sinh dữ liệu mẫu khi ứng dụng khởi động lần đầu (bảng property rỗng).
 * Dùng để chạy demo / test giao diện ngay mà không cần nhập tay.
 * Khi đã có dữ liệu thật, có thể xoá hẳn class này.
 */
@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            AgentRepository agentRepository,
            ProjectRepository projectRepository,
            PropertyRepository propertyRepository,
            NewsArticleRepository newsArticleRepository) {

        return args -> {
            if (propertyRepository.count() > 0) {
                return; // đã có dữ liệu, không seed lại
            }

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // ----- Agent mẫu -----
            Agent agent = new Agent();
            agent.setFullName("Nguyễn Minh Tâm");
            agent.setEmail("tam.nguyen@tayland.vn");
            agent.setPhone("0912345678");
            agent.setPasswordHash(encoder.encode("changeme123"));
            agent.setRole("AGENT");
            agent.setTitle("Chuyên viên tư vấn TÂY LAND");
            agent.setJoinedDate(LocalDate.now().minusYears(5));
            agent.setAvatarUrl("https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?auto=format&fit=crop&w=120&q=75");
            agentRepository.save(agent);

            // ----- Project mẫu -----
            Project vinhomes = newProject(projectRepository,
                    "vinhomes-smart-city", "Vinhomes Smart City", "Vingroup",
                    "Nam Từ Liêm", "Đang mở bán", 82.0, 120.0, 280.0,
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=700&q=75");

            Project splendora = newProject(projectRepository,
                    "splendora-an-khanh", "Splendora An Khánh", "An Khánh JVC",
                    "Hoài Đức", "Đang mở bán", 95.0, 150.0, 264.0,
                    "https://images.unsplash.com/photo-1600047509807-ba8f99d2cdde?auto=format&fit=crop&w=700&q=75");

            Project wonderPark = newProject(projectRepository,
                    "wonder-park-dan-phuong", "Wonder Park Đan Phượng", "CenLand",
                    "Đan Phượng", "Đang cập nhật", null, null, 133.0,
                    "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?auto=format&fit=crop&w=700&q=75");

            // ----- Property mẫu -----
            newProperty(propertyRepository, agent, vinhomes,
                    "biet-thu-song-lap-vinhomes-smart-city-240m2",
                    "Biệt thự song lập Vinhomes Smart City, 240m², hoàn thiện nội thất, sổ đỏ chính chủ",
                    "BIET_THU", "BAN", new BigDecimal("18500000000"), 240.0,
                    5, 4, 4, "Đông Nam", "Sổ đỏ / Sổ hồng", "Đầy đủ",
                    "Nam Từ Liêm", "VIP",
                    "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=500&q=75");

            newProperty(propertyRepository, agent, splendora,
                    "lien-ke-splendora-mat-duong-lon",
                    "Liền kề Splendora mặt đường lớn, kinh doanh tốt, sổ đỏ chính chủ",
                    "LIEN_KE", "BAN", new BigDecimal("12200000000"), 120.0,
                    4, 3, 4, "Nam", "Sổ đỏ / Sổ hồng", "Cơ bản",
                    "Hoài Đức", null,
                    "https://images.unsplash.com/photo-1613977257363-707ba9348227?auto=format&fit=crop&w=500&q=75");

            newProperty(propertyRepository, agent, splendora,
                    "shophouse-geleximco-2-mat-tien",
                    "Shophouse Geleximco 2 mặt tiền, đang cho thuê dòng tiền ổn định",
                    "SHOPHOUSE", "BAN", new BigDecimal("9800000000"), 90.0,
                    null, 3, 3, "Đông", "Hợp đồng mua bán", "Đầy đủ",
                    "Hoài Đức", "MỚI",
                    "https://images.unsplash.com/photo-1600607687920-4e2a09cf159d?auto=format&fit=crop&w=500&q=75");

            newProperty(propertyRepository, agent, wonderPark,
                    "biet-thu-hado-charm-villas-view-ho",
                    "Biệt thự đơn lập Hado Charm Villas, view hồ điều hoà, full nội thất",
                    "BIET_THU", "BAN", new BigDecimal("22000000000"), 300.0,
                    6, 5, 4, "Tây Nam", "Sổ đỏ / Sổ hồng", "Đầy đủ",
                    "Hà Đông", null,
                    "https://images.unsplash.com/photo-1600566753086-00f18fb6b3ea?auto=format&fit=crop&w=500&q=75");

            // ----- Tin tức mẫu -----
            newNews(newsArticleRepository,
                    "vi-sao-dong-tien-dau-tu-dich-chuyen-ve-tay-ha-noi",
                    "Vì sao dòng tiền đầu tư đang dịch chuyển mạnh về trục Tây Hà Nội?",
                    "https://images.unsplash.com/photo-1600047509358-9dc75507daeb?auto=format&fit=crop&w=900&q=75",
                    4);

            newNews(newsArticleRepository,
                    "splendora-mo-ban-phan-khu-moi",
                    "Splendora mở bán phân khu mới, giá đề xuất tăng 9% so với quý trước",
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=900&q=75",
                    3);
        };
    }

    private Project newProject(ProjectRepository repo, String slug, String name, String developer,
                                String district, String status, Double priceFrom, Double priceTo, Double scaleHa,
                                String imageUrl) {
        Project p = new Project();
        p.setSlug(slug);
        p.setName(name);
        p.setDeveloper(developer);
        p.setDistrict(district);
        p.setStatus(status);
        p.setPriceFrom(priceFrom);
        p.setPriceTo(priceTo);
        p.setScaleHa(scaleHa);
        p.setImageUrl(imageUrl);
        return repo.save(p);
    }

    private void newProperty(PropertyRepository repo, Agent agent, Project project,
                              String slug, String title, String propertyType, String transactionType,
                              BigDecimal price, Double area, Integer bedrooms, Integer bathrooms, Integer floors,
                              String direction, String legalStatus, String furniture,
                              String district, String tag, String imageUrl) {
        Property p = new Property();
        p.setSlug(slug);
        p.setTitle(title);
        p.setPropertyType(propertyType);
        p.setTransactionType(transactionType);
        p.setPrice(price);
        p.setArea(area);
        p.setBedrooms(bedrooms);
        p.setBathrooms(bathrooms);
        p.setFloors(floors);
        p.setDirection(direction);
        p.setLegalStatus(legalStatus);
        p.setFurniture(furniture);
        p.setDistrict(district);
        p.setTag(tag);
        p.setImageUrl(imageUrl);
        p.setStatus("ACTIVE");
        p.setAgent(agent);
        p.setProject(project);
        repo.save(p);
    }

    private void newNews(NewsArticleRepository repo, String slug, String title, String imageUrl, int hoursAgo) {
        NewsArticle n = new NewsArticle();
        n.setSlug(slug);
        n.setTitle(title);
        n.setImageUrl(imageUrl);
        n.setPublishedAt(LocalDateTime.now().minusHours(hoursAgo));
        repo.save(n);
    }
}
