package com.viajafacil.user_service.infrastructure.persistence.repository;

import com.viajafacil.user_service.infrastructure.persistence.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStatusRepository extends JpaRepository<UserStatus, Integer> {
}
