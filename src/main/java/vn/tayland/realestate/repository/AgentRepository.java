package vn.tayland.realestate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.tayland.realestate.entity.Agent;

import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, Long> {

    Optional<Agent> findByEmail(String email);
}
