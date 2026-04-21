package ru.rksp.yakunin.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventScheduler {

    private final RestTemplate restTemplate;

    @Value("${data.service.url}")
    private String dataServiceUrl;

    @Value("${report.service.url}")
    private String reportServiceUrl;

    @Scheduled(fixedDelayString = "${scheduler.delay}")
    public void transferEvents() {
        try {
            List<UserEventDto> events = restTemplate.exchange(
                    dataServiceUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<UserEventDto>>() {}
            ).getBody();

            if (events == null || events.isEmpty()) {
                log.info("No events received from data-service");
                return;
            }

            restTemplate.postForEntity(
                    reportServiceUrl,
                    new HttpEntity<>(events),
                    Void.class
            );

            log.info("Transferred {} events from data-service to report-service", events.size());
        } catch (Exception e) {
            log.error("Failed to transfer events", e);
        }
    }
}
