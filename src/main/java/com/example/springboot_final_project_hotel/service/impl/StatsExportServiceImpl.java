package com.example.springboot_final_project_hotel.service.impl;

import com.example.springboot_final_project_hotel.repository.StatEventRepository;
import com.example.springboot_final_project_hotel.service.StatsExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

import static org.apache.kafka.common.utils.Utils.safe;


@Service
@RequiredArgsConstructor
public class StatsExportServiceImpl implements StatsExportService {

    private final StatEventRepository repository;

    @Override
    public byte[] exportAllToCsv() {
        var events = repository.findAll();

        StringBuilder sb = new StringBuilder();
        sb.append("type,userId,checkIn,checkOut,occurredAt\n");

        for (var e : events) {
            sb.append(safe(e.getType())).append(',')
                    .append(e.getUserId() == null ? "" : e.getUserId()).append(',')
                    .append(e.getCheckIn() == null ? "" : e.getCheckIn()).append(',')
                    .append(e.getCheckOut() == null ? "" : e.getCheckOut()).append(',')
                    .append(e.getOccurredAt() == null ? "" : e.getOccurredAt())
                    .append('\n');
        }

        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String safe(String v) {
        if (v == null) return "";
        return v.replace("\"", "\"\"");
    }
}
