package in.manjeet.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.manjeet.entity.Plan;
import in.manjeet.props.AppProperties;
import in.manjeet.service.PlanService;

@RestController
public class PlanRestController {

	@Autowired
	private PlanService planService;
	
	@Autowired
	private AppProperties appProps;
	
	@GetMapping("/categories")
	public ResponseEntity<Map<Integer, String>> planCategories(){
		Map<Integer, String> categories = planService.getPlanCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
		
		
	}
	
	
	@PostMapping("/plan")
	public ResponseEntity<String> savePlan(@RequestBody Plan plan) {
		
		String responseMsg ="";
		
		Map<String, String> messages = appProps.getMessages();
			
		boolean isSaved = planService.savePlan(plan);
		
		if(isSaved) {
			responseMsg = messages.get("planSaveSucc");
		}else {
			responseMsg = messages.get("planSaveFail");
		}
		return new ResponseEntity<>(responseMsg, HttpStatus.CREATED);
			
	}
	
	
	@GetMapping("/plans")
	public ResponseEntity<List<Plan>> Plans(){
		
		List<Plan> allPlans = planService.getAllPlans();
		
		return new ResponseEntity<>(allPlans, HttpStatus.OK);
		
	}
	
	@GetMapping("/plan/{planId}")
	public ResponseEntity<Plan> editPlan(@PathVariable Integer planId){
		
		Plan plan = planService.getPlanById(planId);
		return new ResponseEntity<>(plan, HttpStatus.OK);
		
	}
	
	@PutMapping("/plan")
	public ResponseEntity<String> updatePlan(@RequestBody Plan plan){
		boolean isUpdated = planService.updatePlan(plan);
		
		Map<String,String> messages = appProps.getMessages();
		
		String msg = "";
		if(isUpdated) {
			msg = messages.get("planUpdateSucc");
		}else {
			msg =  messages.get("planUpdateFail");
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/plan/{planId}")
	public ResponseEntity<String> deletePlan(@PathVariable Integer planId){
		
		boolean isDeleted = planService.deletePlanById(planId);
		
		Map<String,String> messages = appProps.getMessages();
		
		String msg ="";
		
		if(isDeleted) {
			msg = messages.get("planDeleteSucc");
		}else {
			msg =  messages.get("planDeleteFail");
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
		
	}
	
	@PutMapping("/status-change,{planId}/{status}")
	public ResponseEntity<String> statusChange(@PathVariable Integer planId, @PathVariable String status){
		
		String msg = "";
		
		Map<String,String> messages = appProps.getMessages();
		
		boolean isStatusChanged = planService.planStatusChange(planId, status);
		
		if(isStatusChanged) {
			msg = messages.get("planStatusChange");
		}else {
			msg = messages.get("planStatusChangeFail");
		}
		
	
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	
	
}
