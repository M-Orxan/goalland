package az.goalland.mapper;

import az.goalland.dto.BranchResponse;
import az.goalland.entity.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface BranchMapper {

    @Mapping(target = "fieldCount", ignore = true)
    BranchResponse toResponse(Branch branch);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Branch toEntity(BranchResponse response);

    List<BranchResponse> toResponseList(List<Branch> branches);
}
