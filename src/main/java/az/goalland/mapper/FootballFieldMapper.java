package az.goalland.mapper;


import az.goalland.dto.FieldResponse;
import az.goalland.entity.FootballField;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface FootballFieldMapper {

    @Mapping(target = "branchId", source = "field.branch.id")
    FieldResponse toResponse(FootballField field);

    @Mapping(target = "branch",ignore = true)
    FootballField toEntity(FieldResponse toResponse);

    List<FieldResponse> toResponseList(List<FootballField> fields);
}
