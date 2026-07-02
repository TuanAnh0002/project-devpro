package vn.tayland.realestate.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import vn.tayland.realestate.entity.Agent;
import vn.tayland.realestate.entity.HomeStat;
import vn.tayland.realestate.entity.NewsArticle;
import vn.tayland.realestate.entity.Project;
import vn.tayland.realestate.entity.Property;
import vn.tayland.realestate.repository.AgentRepository;
import vn.tayland.realestate.repository.HomeStatRepository;
import vn.tayland.realestate.repository.NewsArticleRepository;
import vn.tayland.realestate.repository.ProjectRepository;
import vn.tayland.realestate.repository.PropertyRepository;

/**
 * Sinh dữ liệu THẬT của sàn khi ứng dụng khởi động lần đầu (bảng property rỗng).
 *
 * CÁC CHỖ CẦN ANH TỰ SỬA đều đánh dấu bằng comment "// TODO ANH SUA O DAY".
 * Sau khi sửa xong, nhớ xoá dữ liệu cũ trong MySQL Workbench trước khi chạy lại:
 *   DELETE FROM property;
 *   DELETE FROM agent;
 *   DELETE FROM project;
 */
@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            AgentRepository agentRepository,
            ProjectRepository projectRepository,
            PropertyRepository propertyRepository,
            NewsArticleRepository newsArticleRepository,
            HomeStatRepository homeStatRepository) {

        return args -> {
            if (propertyRepository.count() > 0) {
                return; // đã có dữ liệu, không seed lại
            }

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // ================================================================
            // ----- THONG TIN CUA ANH (moi gioi / chu san) -----
            // ================================================================
            Agent agent = new Agent();
            agent.setFullName("Nguyễn Văn A");                            // TODO ANH SUA O DAY - ten that
            agent.setEmail("email-that-cua-anh@gmail.com");                // TODO ANH SUA O DAY - dung de dang nhap
            agent.setPhone("0900000000");                                  // TODO ANH SUA O DAY - SDT that, hien o nut "Hien so"
            agent.setPasswordHash(encoder.encode("doimatkhaunay123"));     // TODO ANH SUA O DAY - mat khau dang nhap, doi ngay
            agent.setRole("AGENT");
            agent.setTitle("Chuyên viên tư vấn BĐS Tây Hà Nội");
            agent.setJoinedDate(LocalDate.now().minusYears(5));            // TODO ANH SUA O DAY - so nam kinh nghiem that
            agent.setAvatarUrl("https://DUONG-DAN-ANH-DAI-DIEN-CUA-ANH.jpg"); // TODO ANH SUA O DAY
            agentRepository.save(agent);

            // ================================================================
            // ----- CAC DU AN ANH DANG BAN -----
            // Sửa/thêm/bớt tuỳ dự án thật anh đang khai thác.
            // ================================================================
            Project vinhomes = newProject(projectRepository,
                    "vinhomes-smart-city", "Vinhomes Smart City", "Vingroup",
                    "Nam Từ Liêm", "Đang mở bán",
                    82.0,   // TODO ANH SUA O DAY - gia tu (trieu/m2)
                    120.0,  // gia den (trieu/m2)
                    280.0,  // quy mo (ha)
                    "https://DUONG-DAN-ANH-DU-AN-1.jpg"); // TODO ANH SUA O DAY

            Project splendora = newProject(projectRepository,
                    "splendora-an-khanh", "Splendora An Khánh", "An Khánh JVC",
                    "Hoài Đức", "Đang mở bán",
                    95.0, 150.0, 264.0,
                    "https://DUONG-DAN-ANH-DU-AN-2.jpg"); // TODO ANH SUA O DAY

            // TODO ANH SUA O DAY - them cac du an khac anh dang ban, copy theo mau tren,
            // vi du: Nam An Khanh, Geleximco, Hado Charm Villas, Wonder Park...

            // ================================================================
            // ----- CAC TIN DANG THAT DANG BAN -----
            // Mỗi khối newProperty(...) là 1 tin. Copy nguyên khối, đổi số liệu,
            // dán tiếp bên dưới nếu muốn thêm tin. KHÔNG để 2 tin trùng slug.
            // ================================================================

            newProperty(propertyRepository, agent, vinhomes,
                    "slug-tin-dang-1-doi-ten-cho-de-nho",                  // TODO ANH SUA - chu thuong, khong dau, noi bang "-"
                    "Tiêu đề tin đăng 1 — ví dụ: Biệt thự song lập Vinhomes Smart City 240m²", // TODO ANH SUA
                    "BIET_THU",           // TODO ANH SUA - BIET_THU / LIEN_KE / SHOPHOUSE / DAT_NEN / NHA_MAT_PHO / CHUNG_CU
                    "BAN",                 // BAN / CHO_THUE
                    new BigDecimal("18500000000"), // TODO ANH SUA - gia VND, viet du so 0 (18,5 ty = 18500000000)
                    240.0,                 // TODO ANH SUA - dien tich m2
                    5,                     // TODO ANH SUA - so phong ngu
                    4,                     // TODO ANH SUA - so phong tam
                    4,                     // TODO ANH SUA - so tang
                    "Đông Nam",            // TODO ANH SUA - huong nha
                    "Sổ đỏ / Sổ hồng",     // TODO ANH SUA - phap ly
                    "Đầy đủ",              // TODO ANH SUA - noi that
                    "Nam Từ Liêm",         // TODO ANH SUA - quan/huyen
                    "VIP",                 // TODO ANH SUA - "VIP" / "MỚI" / null (khong co thi xoa dau ngoac kep, de null)
                    "https://DUONG-DAN-ANH-TIN-1.jpg"); // TODO ANH SUA

            newProperty(propertyRepository, agent, splendora,
                    "slug-tin-dang-2-doi-ten-cho-de-nho",                  // TODO ANH SUA
                    "Tiêu đề tin đăng 2",                                   // TODO ANH SUA
                    "LIEN_KE",
                    "BAN",
                    new BigDecimal("12200000000"),  // TODO ANH SUA
                    120.0,                            // TODO ANH SUA
                    4, 3, 4,                           // TODO ANH SUA
                    "Nam",                             // TODO ANH SUA
                    "Sổ đỏ / Sổ hồng",
                    "Cơ bản",                          // TODO ANH SUA
                    "Hoài Đức",                        // TODO ANH SUA
                    null,
                    "https://DUONG-DAN-ANH-TIN-2.jpg"); // TODO ANH SUA

            // TODO ANH SUA O DAY - copy khoi newProperty(...) o tren, dan tiep,
            // doi so lieu cho tin thu 3, thu 4... muon bao nhieu tin thi dan bay nhieu khoi.

            // ================================================================
            // ----- TIN TUC (khong bat buoc, co the de nguyen hoac xoa) -----
            // ================================================================
            newNews(newsArticleRepository,
                    "vi-sao-dong-tien-dau-tu-dich-chuyen-ve-tay-ha-noi",
                    "Vì sao dòng tiền đầu tư đang dịch chuyển mạnh về trục Tây Hà Nội?",
                    "https://images.unsplash.com/photo-1600047509358-9dc75507daeb?auto=format&fit=crop&w=900&q=75",
                    4);

            // ================================================================
            // ----- SO LIEU DAI BANG TRANG CHU (620+, 12, 8 nam, 98%...) -----
            // Sau nay muon doi so, chi can sua truc tiep trong bang home_stat
            // (qua trang Admin sau nay, hoac UPDATE thang trong MySQL Workbench),
            // KHONG can dong lai app.
            // ================================================================
            newHomeStat(homeStatRepository, "620+", "Tin đăng biệt thự / liền kề đang hoạt động", 1); // TODO ANH SUA - so tin that
            newHomeStat(homeStatRepository, "12", "Dự án hợp tác trực tiếp khu Tây Hà Nội", 2);        // TODO ANH SUA
            newHomeStat(homeStatRepository, "8 năm", "Kinh nghiệm môi giới tại địa bàn", 3);            // TODO ANH SUA
            newHomeStat(homeStatRepository, "98%", "Tin đăng có xác thực pháp lý", 4);                  // TODO ANH SUA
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

    private void newHomeStat(HomeStatRepository repo, String value, String label, int sortOrder) {
        HomeStat s = new HomeStat();
        s.setStatValue(value);
        s.setStatLabel(label);
        s.setSortOrder(sortOrder);
        repo.save(s);
    }
}