package com.viajafacil.user_service.infrastructure.persistence.repository;

import com.viajafacil.user_service.infrastructure.persistence.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
