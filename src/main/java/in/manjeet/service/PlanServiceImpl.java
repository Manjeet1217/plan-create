package in.manjeet.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.manjeet.entity.Plan;
import in.manjeet.entity.PlanCategory;
import in.manjeet.repository.PlanCategoryRepo;
import in.manjeet.repository.PlanRepo;

@Service
public class PlanServiceImpl implements PlanService {

	@Autowired
	private PlanRepo planRepo;
	
	@Autowired
	private PlanCategoryRepo planCategoryRepo;
	
	public Map<Integer, String> getPlanCategories() {
		
		List<PlanCategory> categories = planCategoryRepo.findAll();
		
		Map<Integer, String> categoryMap = new HashMap<>();
		
		categories.forEach(category -> {
			categoryMap.put(category.getCategotyId(), category.getCategoryName());
			
		});
		
		return categoryMap;
	}

	public boolean savePlan(Plan plan) {
		
		Plan saved = planRepo.save(plan);
		
//		if(saved.getPlanId() != null) {
//			return true;
//		}else {
//			return false;
//		}	
		
	//	return saved.getPlanId() != null ? true :false;
		
		return saved.getPlanId() != null;
		
	}
		

	public List<Plan> getAllPlans() {
	
		return planRepo.findAll();
	}

	public Plan getPlanById(Integer planId) {
		
		Optional<Plan> findById = planRepo.findById(planId);
		
		if(findById.isPresent()) {
			return findById.get();
		}
		return null;
	}

	public boolean updatePlan(Plan plan) {
	
		Plan save = planRepo.save(plan);
		
		return plan.getPlanId() != null;
		
	}

	public boolean deletePlanById(Integer planId) {

		boolean status =  false;
		
		try{
			planRepo.deleteById(planId);
			status = true;
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return status;
	}

	public boolean planStatusChange(Integer id , String activeSw) {
		
		Optional<Plan> findById = planRepo.findById(id);
		if(findById.isPresent()) {
			Plan plan = findById.get();
			plan.setActiveSw(activeSw);
			planRepo.save(plan);
			return true;
		}
		
		return false;
	}

}
