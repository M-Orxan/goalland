package az.goalland.repository;

import az.goalland.entity.FootballField;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FootballFieldRepository extends JpaRepository<FootballField,Long> {

    interface BranchFieldCount {
        Long getBranchId();
        long getFieldCount();
    }

    int countByBranchId(Long branchId);

    @Query("select f.branch.id as branchId, count(f) as fieldCount " +
            "from FootballField f group by f.branch.id")
    List<BranchFieldCount> countFieldsGroupedByBranch();

    List<FootballField> findByBranchIdOrderByFieldNumber(Long branchId);
}
