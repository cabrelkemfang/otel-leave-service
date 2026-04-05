package io.growtogether.otelleaveservice.mapper;

import io.growtogether.otelleaveservice.dto.LeaveRequestRequest;
import io.growtogether.otelleaveservice.dto.LeaveRequestResponse;
import io.growtogether.otelleaveservice.entity.LeaveRequestEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface LeaveRequestMapper {

    @Mapping(target = "leaveRequestId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LeaveRequestEntity toEntity(LeaveRequestRequest request);

    LeaveRequestResponse toResponse(LeaveRequestEntity entity);
}
