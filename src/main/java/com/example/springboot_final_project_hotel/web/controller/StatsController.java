package com.example.springboot_final_project_hotel.web.controller;


import com.example.springboot_final_project_hotel.service.StatsExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsExportService exportService;

    @GetMapping("/export")
    public ResponseEntity<ByteArrayResource> exportCsv() {
        byte[] csv = exportService.exportAllToCsv();

        ByteArrayResource resource = new ByteArrayResource(csv);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("text/csv"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"stats.csv\"")
                .contentLength(csv.length)
                .body(resource);
    }
}
