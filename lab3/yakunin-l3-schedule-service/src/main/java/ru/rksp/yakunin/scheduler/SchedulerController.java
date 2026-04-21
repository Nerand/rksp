package ru.rksp.yakunin.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SchedulerController {

    private final EventScheduler eventScheduler;

    @PostMapping("/scheduler/run")
    public ResponseEntity<String> runNow() {
        eventScheduler.transferEvents();
        return ResponseEntity.ok("Scheduler executed");
    }
}
