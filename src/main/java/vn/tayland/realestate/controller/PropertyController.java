package vn.tayland.realestate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import vn.tayland.realestate.entity.Property;
import vn.tayland.realestate.repository.PropertyRepository;

import java.util.List;

@Controller
public class PropertyController {

    @Autowired
    private PropertyRepository propertyRepository;

    /**
     * Trang danh sách: GET /nha-dat-ban?loai=biet-thu-lien-ke&khuvuc=nam-tu-liem&page=0
     * "loai" là optional — không truyền thì lấy tất cả loại hình đang bán.
     */
    @GetMapping("/nha-dat-ban")
    public String list(
            @RequestParam(required = false) String loai,
            @RequestParam(required = false) String khuvuc,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 12, Sort.by(Sort.Direction.DESC, "id"));

        Page<Property> result;
        if (loai != null && !loai.isBlank()) {
            String propertyTypeCode = mapLoaiToPropertyType(loai);
            result = propertyRepository.findByTransactionTypeAndPropertyTypeAndStatus(
                    "BAN", propertyTypeCode, "ACTIVE", pageable);
        } else {
            result = propertyRepository.findByTransactionTypeAndStatus("BAN", "ACTIVE", pageable);
        }

        model.addAttribute("pageTitle", "Bán biệt thự, liền kề Tây Hà Nội");
        model.addAttribute("properties", result.getContent());
        model.addAttribute("totalResults", result.getTotalElements());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());

        // Tin đầu tiên (nếu có) dùng làm card VIP nổi bật trên đầu danh sách
        if (!result.getContent().isEmpty()) {
            model.addAttribute("vipProperty", result.getContent().get(0));
        }

        return "property/list"; // -> templates/property/list.html
    }

    /**
     * Trang chi tiết: GET /nha-dat-ban/{slug}
     */
    @GetMapping("/nha-dat-ban/{slug}")
    public String detail(@PathVariable String slug, Model model) {
        Property property = propertyRepository.findBySlug(slug)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tin đăng: " + slug));

        List<Property> similar = property.getProject() != null
                ? propertyRepository.findTop4ByProjectIdAndIdNot(property.getProject().getId(), property.getId())
                : List.of();

        model.addAttribute("pageTitle", property.getTitle());
        model.addAttribute("property", property);
        model.addAttribute("similarProperties", similar);

        return "property/detail"; // -> templates/property/detail.html
    }

    /** Ánh xạ slug loại hình trên URL sang mã lưu trong DB (PropertyType) */
    private String mapLoaiToPropertyType(String loai) {
        return switch (loai) {
            case "biet-thu-lien-ke" -> "BIET_THU"; // hoặc tách riêng LIEN_KE nếu cần lọc kỹ hơn
            case "shophouse" -> "SHOPHOUSE";
            case "dat-nen-du-an" -> "DAT_NEN";
            case "nha-mat-pho" -> "NHA_MAT_PHO";
            case "chung-cu" -> "CHUNG_CU";
            case "dat" -> "DAT";
            default -> "BIET_THU";
        };
    }
}
