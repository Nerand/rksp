package ru.rksp.yakunin.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentMessageController {

    private final StudentMessageRepository repository;

    @GetMapping("/api/consumer/students")
    public List<StudentMessageEntity> getAll() {
        return repository.findAll();
    }
}
