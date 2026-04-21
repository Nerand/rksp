package ru.rksp.yakunin.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.rksp.yakunin.events.api.UserEventApi;
import ru.rksp.yakunin.events.model.UserEvent;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserEventController implements UserEventApi {

    private final UserEventRepository userEventRepository;

    @Override
    public ResponseEntity<List<UserEvent>> getEvents() {
        List<UserEvent> response = userEventRepository.findAll().stream()
                .map(entity -> {
                    UserEvent event = new UserEvent();
                    event.setEventType(entity.getEventType());
                    event.setEventTime(entity.getEventTime());
                    return event;
                })
                .toList();

        return ResponseEntity.ok(response);
    }
}
