package vn.tayland.realestate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.tayland.realestate.entity.HomeStat;

public interface HomeStatRepository extends JpaRepository<HomeStat, Long> {

    List<HomeStat> findAllByOrderBySortOrderAsc();
}