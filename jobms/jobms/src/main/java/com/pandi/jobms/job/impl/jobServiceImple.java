package com.pandi.jobms.job.impl;
import com.pandi.jobms.job.Job;
import com.pandi.jobms.job.JobRepository;
import com.pandi.jobms.job.clients.CompanyClient;
import com.pandi.jobms.job.clients.ReviewClient;
import com.pandi.jobms.job.dto.JobDTO;
import com.pandi.jobms.job.external.Company;
import com.pandi.jobms.job.external.Review;
import com.pandi.jobms.job.jobService;
import com.pandi.jobms.job.mapper.jobMapper;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class jobServiceImple implements jobService {
	
	JobRepository jrp;

	@Autowired
	RestTemplate restTemplate;

    private CompanyClient companyClient;
	private ReviewClient reviewClient;

	public jobServiceImple(JobRepository jrp,CompanyClient companyClient,ReviewClient reviewClient) {
		
		this.jrp = jrp;
		this.companyClient=companyClient;
		this.reviewClient=reviewClient;
	}	
	@Override
//	@CircuitBreaker(name= "companyBreaker",
//			fallbackMethod = "companyBreakerFallback")
//	@Retry(name= "companyRetry",
//			fallbackMethod = "companyBreakerFallback")
	@RateLimiter(name= "companyRetry",
			fallbackMethod = "companyBreakerFallback")
	public List<JobDTO> findAll() {
		List<Job> jobs = jrp.findAll();
		List<JobDTO> jobDTOS = new ArrayList<>();
		return jobs.stream().map(this::convertToDto).collect(Collectors.toList());
	}
	public List<String> companyBreakerFallback(Exception e){
		List<String> list=new ArrayList<>();
		list.add("dummy");
		return list;

	}

	private JobDTO convertToDto(Job job){
			//RestTemplate restTemplate= new RestTemplate();
			Company company=companyClient.getCompany(job.getCompanyId());
		    List<Review> reviews=reviewClient.getReviews(job.getCompanyId());


			JobDTO jobDTO = jobMapper.mapToJobWithCompanyDto(job,company,reviews);
			//jobDTO.setCompany(company);
			return jobDTO;

	}

	@Override
	public void createJob(Job job) {
		// TODO Auto-generated method stub
		jrp.save(job);
		
	}

	@Override
	public JobDTO getJobById(Long id) {
		Job job= jrp.findById(id).orElse(null);
		return convertToDto(job);
	}

	@Override
	public boolean deleteJobById(Long id) {
		// TODO Auto-generated method stub
//		Iterator<Job> i =jobs.iterator();
//		while(i.hasNext()) {
//			Job job=i.next();
//			if(job.getId().equals(id)) {
//				i.remove();
//				return true;
//			}
//		}
//		return false;
		try {
			jrp.deleteById(id);
			return true;
		}catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean updateJob(Long id, Job job) {
		// TODO Auto-generated method stub
		Optional<Job> jOp= jrp.findById(id);
		if(jOp.isPresent()) {
			Job j= jOp.get();
			j.setDescription(job.getDescription());
			j.setLocation(job.getLocation());
			j.setTitle(job.getTitle());
			j.setMaxSalary(job.getMaxSalary());
			j.setMinSalary(job.getMinSalary());
			jrp.save(j);
			return true;
		}
		return false;
	}
		
}
