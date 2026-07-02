package vn.tayland.realestate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.tayland.realestate.entity.NewsArticle;

import java.util.List;

public interface NewsArticleRepository extends JpaRepository<NewsArticle, Long> {

    List<NewsArticle> findTop5ByOrderByPublishedAtDesc();
}
