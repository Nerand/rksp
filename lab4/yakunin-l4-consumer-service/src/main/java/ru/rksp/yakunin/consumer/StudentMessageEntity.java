package ru.rksp.yakunin.consumer;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "student_message", schema = "utmn")
public class StudentMessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "passport", nullable = false)
    private String passport;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
}
