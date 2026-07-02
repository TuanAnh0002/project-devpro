package vn.tayland.realestate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import vn.tayland.realestate.repository.HomeStatRepository;
import vn.tayland.realestate.repository.NewsArticleRepository;
import vn.tayland.realestate.repository.ProjectRepository;
import vn.tayland.realestate.repository.PropertyRepository;

@Controller
public class HomeController {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private NewsArticleRepository newsArticleRepository;

    @Autowired
    private HomeStatRepository homeStatRepository; // MỚI THÊM

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("pageTitle", "Trang chủ");

        // 4 tin đăng bán nổi bật nhất (xem nhiều nhất)
        model.addAttribute("featuredProperties",
                propertyRepository.findTop4ByStatusOrderByViewCountDesc("ACTIVE"));

        // 3 dự án mới nhất
        model.addAttribute("featuredProjects",
                projectRepository.findTop3ByOrderByIdDesc());

        // 5 tin tức mới nhất
        model.addAttribute("newsList",
                newsArticleRepository.findTop5ByOrderByPublishedAtDesc());

        // MỚI THÊM — 4 số liệu ở dải băng trang chủ (620+, 12, 8 năm, 98%...), lấy từ DB
        model.addAttribute("homeStats",
                homeStatRepository.findAllByOrderBySortOrderAsc());

        return "index"; // -> templates/index.html
    }
}