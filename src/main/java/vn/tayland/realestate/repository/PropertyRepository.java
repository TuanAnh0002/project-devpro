package vn.tayland.realestate.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.tayland.realestate.entity.Property;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends JpaRepository<Property, Long> {

    Optional<Property> findBySlug(String slug);

    Page<Property> findByTransactionTypeAndStatus(String transactionType, String status, Pageable pageable);

    Page<Property> findByTransactionTypeAndPropertyTypeAndStatus(
            String transactionType, String propertyType, String status, Pageable pageable);

    List<Property> findTop4ByProjectIdAndIdNot(Long projectId, Long excludeId);

    List<Property> findTop4ByStatusOrderByViewCountDesc(String status);
}
