package ru.rksp.yakunin.service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserEventRepository extends JpaRepository<UserEventEntity, Long> {
}
