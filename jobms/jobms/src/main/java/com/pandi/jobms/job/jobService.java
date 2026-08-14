package com.pandi.jobms.job;

import com.pandi.jobms.job.dto.JobDTO;

import java.util.List;

public interface jobService {
	List<JobDTO> findAll();
	void createJob(Job job);
	JobDTO getJobById(Long id);
	boolean deleteJobById(Long id);
	boolean updateJob(Long id, Job job);
	
}
