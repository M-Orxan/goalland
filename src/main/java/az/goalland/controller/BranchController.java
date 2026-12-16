package az.goalland.controller;

import az.goalland.dto.AvailableFieldsResponse;
import az.goalland.dto.BranchResponse;
import az.goalland.dto.DailyAvailabilityResponse;
import az.goalland.dto.FieldResponse;
import az.goalland.service.AvailabilityService;
import az.goalland.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("api/v1/branch")
@RequiredArgsConstructor
public class BranchController {
    private final BranchService branchService;
    private final AvailabilityService availabilityService;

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

    @GetMapping("/{branchId}/available-fields")
    public ResponseEntity<AvailableFieldsResponse> getAvailableFields(
            @PathVariable Long branchId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime time) {
        return ResponseEntity.ok(availabilityService.getAvailableFields(branchId, date, time));
    }

    @GetMapping("/{branchId}/availability")
    public ResponseEntity<DailyAvailabilityResponse> getDailyAvailability(
            @PathVariable Long branchId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(availabilityService.getDailyAvailability(branchId, date));
    }
}
