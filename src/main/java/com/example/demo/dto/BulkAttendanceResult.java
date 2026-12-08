package com.example.demo.dto;

public record BulkAttendanceResult(
        int savedCount,
        int skippedCount) {
}
