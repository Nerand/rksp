package ru.rksp.yakunin.gate;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import ru.rksp.yakunin.gate.api.StudentGateApi;
import ru.rksp.yakunin.gate.model.StudentGateCreateRequest;
import ru.rksp.yakunin.gate.model.StudentGateResponse;

@RestController
@RequiredArgsConstructor
public class StudentGateController implements StudentGateApi {

    private final RestTemplate restTemplate;

    @Value("${data.service.url}")
    private String dataServiceUrl;

    @Override
    public ResponseEntity<StudentGateResponse> createStudent(StudentGateCreateRequest request) {
        StudentGateResponse response = restTemplate.postForObject(
                dataServiceUrl + "/students",
                request,
                StudentGateResponse.class
        );

        return ResponseEntity.status(201).body(response);
    }
}
