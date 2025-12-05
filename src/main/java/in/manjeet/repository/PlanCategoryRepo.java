package in.manjeet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.manjeet.entity.PlanCategory;

public interface PlanCategoryRepo extends JpaRepository<PlanCategory, Integer> {

}
