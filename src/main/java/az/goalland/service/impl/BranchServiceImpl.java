package az.goalland.service.impl;

import az.goalland.dto.BranchResponse;
import az.goalland.dto.FieldResponse;
import az.goalland.entity.Branch;
import az.goalland.entity.FootballField;
import az.goalland.exception.ErrorCode;
import az.goalland.exception.ResourceNotFoundException;
import az.goalland.mapper.BranchMapper;
import az.goalland.mapper.FootballFieldMapper;
import az.goalland.repository.BranchRepository;
import az.goalland.repository.FootballFieldRepository;
import az.goalland.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final FootballFieldRepository footballFieldRepository;
    private final BranchMapper branchMapper;
    private final FootballFieldMapper footballFieldMapper;

    @Override
    public List<BranchResponse> getAll() {
        List<Branch> branches = branchRepository.findAll();

        Map<Long, Integer> counts = new HashMap<>();
        footballFieldRepository.countFieldsGroupedByBranch()
                .forEach(c -> counts.put(c.getBranchId(), (int) c.getFieldCount()));

        return branches.stream()
                .map(b -> {
                    BranchResponse base = branchMapper.toResponse(b);
                    return new BranchResponse(base.id(), base.name(), base.address(),
                            base.description(), counts.getOrDefault(b.getId(), 0));
                })
                .toList();
    }

    @Override
    public BranchResponse getById(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.BRANCH_NOT_FOUND));
        BranchResponse base = branchMapper.toResponse(branch);
        return new BranchResponse(base.id(), base.name(), base.address(),
                base.description(), footballFieldRepository.countByBranchId(id));
    }

    @Override
    public List<FieldResponse> getFieldsByBranchId(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.BRANCH_NOT_FOUND));
        List<FootballField> fields=footballFieldRepository.findByBranchIdOrderByFieldNumber(branch.getId());
        return footballFieldMapper.toResponseList(fields);
    }


}
