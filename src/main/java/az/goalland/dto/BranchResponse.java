package az.goalland.dto;

public record BranchResponse(Long id,
                             String name,
                             String address,
                             String description,
                             int fieldCount) {
}
