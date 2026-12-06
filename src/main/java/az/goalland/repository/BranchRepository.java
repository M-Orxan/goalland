package az.goalland.repository;

import az.goalland.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface BranchRepository extends JpaRepository<Branch,Long> {

}
