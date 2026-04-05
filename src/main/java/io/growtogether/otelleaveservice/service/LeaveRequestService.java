package io.growtogether.otelleaveservice.service;


import io.growtogether.otelleaveservice.dto.LeaveRequestRequest;
import io.growtogether.otelleaveservice.dto.LeaveRequestResponse;
import io.growtogether.otelleaveservice.dto.PaginatedResponse;
import io.growtogether.otelleaveservice.entity.LeaveStatus;
import org.springframework.data.domain.Pageable;

public interface LeaveRequestService {

    LeaveRequestResponse create(LeaveRequestRequest request);

    LeaveRequestResponse findById(Long id);

    PaginatedResponse<LeaveRequestResponse> findAll(Pageable pageable);

    PaginatedResponse<LeaveRequestResponse> findByEmployeeId(Long employeeId, Pageable pageable);

    PaginatedResponse<LeaveRequestResponse> findByStatus(LeaveStatus status, Pageable pageable);

    LeaveRequestResponse approve(Long id);

    LeaveRequestResponse reject(Long id);

    void delete(Long id);
}
