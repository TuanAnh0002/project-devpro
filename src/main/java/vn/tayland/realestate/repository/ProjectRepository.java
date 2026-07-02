package vn.tayland.realestate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.tayland.realestate.entity.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findBySlug(String slug);

    List<Project> findTop3ByOrderByIdDesc();
}
