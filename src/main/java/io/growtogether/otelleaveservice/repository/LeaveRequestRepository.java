package io.growtogether.otelleaveservice.repository;


import io.growtogether.otelleaveservice.entity.LeaveRequestEntity;
import io.growtogether.otelleaveservice.entity.LeaveStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequestEntity, Long> {
    Page<LeaveRequestEntity> findByEmployeeId(Long employeeId, Pageable pageable);

    Page<LeaveRequestEntity> findByStatus(LeaveStatus status, Pageable pageable);
}
