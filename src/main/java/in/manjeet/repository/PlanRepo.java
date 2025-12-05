package in.manjeet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.manjeet.entity.Plan;

public interface PlanRepo extends JpaRepository<Plan, Integer> {

}
