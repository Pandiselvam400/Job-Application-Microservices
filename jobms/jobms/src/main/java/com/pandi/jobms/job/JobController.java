package com.pandi.jobms.job;

import com.pandi.jobms.job.dto.JobDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
	
	@Autowired
	jobService js;
	
	@GetMapping
	public ResponseEntity<List<JobDTO>> findAll(){
		return ResponseEntity.ok(js.findAll());
	}
	
	@PostMapping
	public ResponseEntity<String> createJob(@RequestBody Job job) {
		js.createJob(job);
		return new ResponseEntity<>("job added",HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<JobDTO> getJobById(@PathVariable Long id) {
		JobDTO jobDTO =js.getJobById(id);
		if(jobDTO !=null) {
			return new ResponseEntity<>(jobDTO,HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delJob(@PathVariable Long id){
		boolean delete=js.deleteJobById(id);
		if(delete) {
			return new ResponseEntity<>("deleted Successfully",HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateJob(@PathVariable Long id,@RequestBody Job job){
		boolean updated=js.updateJob(id,job);
		if(updated) {
			return ResponseEntity.ok("job updated");
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
}
