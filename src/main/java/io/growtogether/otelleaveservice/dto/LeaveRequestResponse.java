package io.growtogether.otelleaveservice.dto;

import io.growtogether.otelleaveservice.entity.LeaveStatus;
import io.growtogether.otelleaveservice.entity.LeaveType;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record LeaveRequestResponse(Long leaveRequestId,
                                   Long employeeId,
                                   LeaveType leaveType,
                                   LeaveStatus status,
                                   LocalDate startDate,
                                   LocalDate endDate,
                                   String reason,
                                   LocalDateTime createdAt,
                                   LocalDateTime updatedAt) {
}
