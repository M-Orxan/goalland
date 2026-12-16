package az.goalland.service;

import az.goalland.dto.BranchResponse;
import az.goalland.dto.FieldResponse;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BranchService {
    public List<BranchResponse> getAll();
    public BranchResponse getById(Long id);
    public List<FieldResponse> getFieldsByBranchId(Long id);
}
