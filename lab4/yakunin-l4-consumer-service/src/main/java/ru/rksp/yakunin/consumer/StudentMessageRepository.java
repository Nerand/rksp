package ru.rksp.yakunin.consumer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentMessageRepository extends JpaRepository<StudentMessageEntity, Long> {
}
