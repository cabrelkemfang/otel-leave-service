package io.growtogether.otelleaveservice.service.impl;

import io.growtogether.otelleaveservice.dto.LeaveRequestRequest;
import io.growtogether.otelleaveservice.dto.LeaveRequestResponse;
import io.growtogether.otelleaveservice.dto.PaginatedResponse;
import io.growtogether.otelleaveservice.entity.LeaveRequestEntity;
import io.growtogether.otelleaveservice.entity.LeaveStatus;
import io.growtogether.otelleaveservice.exception.LeaveRequestNotFoundException;
import io.growtogether.otelleaveservice.exception.LeaveRequestStatusException;
import io.growtogether.otelleaveservice.mapper.LeaveRequestMapper;
import io.growtogether.otelleaveservice.repository.LeaveRequestRepository;
import io.growtogether.otelleaveservice.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveRequestMapper leaveRequestMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public LeaveRequestResponse create(LeaveRequestRequest request) {
        if (!employeeRepository.existsById(request.getEmployeeId())) {
            throw new EmployeeNotFoundException(request.getEmployeeId());
        }
        if (!request.getEndDate().isAfter(request.getStartDate())) {
            throw new LeaveRequestStatusException("End date must be after start date");
        }
        LeaveRequestEntity entity = leaveRequestMapper.toEntity(request);
        return leaveRequestMapper.toResponse(leaveRequestRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public LeaveRequestResponse findById(Long id) {
        return leaveRequestRepository.findById(id)
                .map(leaveRequestMapper::toResponse)
                .orElseThrow(() -> new LeaveRequestNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PaginatedResponse<LeaveRequestResponse> findAll(Pageable pageable) {
        return toPage(leaveRequestRepository.findAll(pageable));
    }

    @Override
    @Transactional(readOnly = true)
    public PaginatedResponse<LeaveRequestResponse> findByEmployeeId(Long employeeId, Pageable pageable) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new EmployeeNotFoundException(employeeId);
        }
        return toPage(leaveRequestRepository.findByEmployeeId(employeeId, pageable));
    }

    @Override
    @Transactional(readOnly = true)
    public PaginatedResponse<LeaveRequestResponse> findByStatus(LeaveStatus status, Pageable pageable) {
        return toPage(leaveRequestRepository.findByStatus(status, pageable));
    }

    @Override
    @Transactional
    public LeaveRequestResponse approve(Long id) {
        LeaveRequestEntity entity = getEntityOrThrow(id);
        if (entity.getStatus() != LeaveStatus.PENDING) {
            throw new LeaveRequestStatusException("Only PENDING requests can be approved");
        }
        entity.setStatus(LeaveStatus.APPROVED);
        return leaveRequestMapper.toResponse(leaveRequestRepository.save(entity));
    }

    @Override
    @Transactional
    public LeaveRequestResponse reject(Long id) {
        LeaveRequestEntity entity = getEntityOrThrow(id);
        if (entity.getStatus() != LeaveStatus.PENDING) {
            throw new LeaveRequestStatusException("Only PENDING requests can be rejected");
        }
        entity.setStatus(LeaveStatus.REJECTED);
        return leaveRequestMapper.toResponse(leaveRequestRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!leaveRequestRepository.existsById(id)) {
            throw new LeaveRequestNotFoundException(id);
        }
        leaveRequestRepository.deleteById(id);
    }

    private LeaveRequestEntity getEntityOrThrow(Long id) {
        return leaveRequestRepository.findById(id)
                .orElseThrow(() -> new LeaveRequestNotFoundException(id));
    }

    private PaginatedResponse<LeaveRequestResponse> toPage(Page<LeaveRequestEntity> page) {
        return PaginatedResponse.<LeaveRequestResponse>builder()
                .response(page.getContent().stream().map(leaveRequestMapper::toResponse).toList())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .currentPage(page.getNumber())
                .pageSize(page.getSize())
                .build();
    }
}
