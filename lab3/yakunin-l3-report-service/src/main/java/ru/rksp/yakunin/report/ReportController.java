package ru.rksp.yakunin.report;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.rksp.yakunin.report.api.ReportApi;
import ru.rksp.yakunin.report.model.EventStat;
import ru.rksp.yakunin.report.model.UserEvent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReportController implements ReportApi {

    private final Connection clickHouseConnection;

    @Override
    public ResponseEntity<Void> saveEvents(List<UserEvent> userEvents) {
        try {
            long nextId = 1L;
            try (Statement statement = clickHouseConnection.createStatement();
                 ResultSet rs = statement.executeQuery("SELECT coalesce(max(id), 0) FROM analytics.user_events")) {
                if (rs.next()) {
                    nextId = rs.getLong(1) + 1;
                }
            }

            String sql = "INSERT INTO analytics.user_events (event_date, event_time, id, event_type) VALUES (?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = clickHouseConnection.prepareStatement(sql)) {
                for (UserEvent event : userEvents) {
                    var dt = event.getEventTime().withOffsetSameInstant(ZoneOffset.UTC).toLocalDateTime();
                    preparedStatement.setDate(1, java.sql.Date.valueOf(dt.toLocalDate()));
                    preparedStatement.setTimestamp(2, java.sql.Timestamp.valueOf(dt));
                    preparedStatement.setLong(3, nextId++);
                    preparedStatement.setString(4, event.getEventType());
                    preparedStatement.addBatch();
                }
                preparedStatement.executeBatch();
            }

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new RuntimeException("Failed to save events to ClickHouse", e);
        }
    }

    @Override
    public ResponseEntity<List<EventStat>> getStats() {
        try {
            List<EventStat> result = new ArrayList<>();
            try (Statement statement = clickHouseConnection.createStatement();
                 ResultSet rs = statement.executeQuery(
                         "SELECT event_type, count(*) as cnt FROM analytics.user_events GROUP BY event_type ORDER BY event_type")) {
                while (rs.next()) {
                    EventStat stat = new EventStat();
                    stat.setEventType(rs.getString("event_type"));
                    stat.setCount(rs.getLong("cnt"));
                    result.add(stat);
                }
            }
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read stats from ClickHouse", e);
        }
    }
}
