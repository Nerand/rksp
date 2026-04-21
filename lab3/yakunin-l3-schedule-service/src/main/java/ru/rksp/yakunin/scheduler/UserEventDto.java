package ru.rksp.yakunin.scheduler;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class UserEventDto {
    private String eventType;
    private OffsetDateTime eventTime;
}
