package az.goalland.controller;

import az.goalland.dto.BranchResponse;
import az.goalland.dto.FieldResponse;
import az.goalland.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/branch")
@RequiredArgsConstructor
public class BranchController {
    private final BranchService branchService;

    @GetMapping
    public ResponseEntity<List<BranchResponse>> getAll(){
        return ResponseEntity.ok( branchService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(branchService.getById(id));
    }

    @GetMapping("{branchId}/fields")
    public ResponseEntity<List<FieldResponse>> getFieldsByBranchId(@PathVariable Long branchId) {
        return ResponseEntity.ok(branchService.getFieldsByBranchId(branchId));
    }
}
