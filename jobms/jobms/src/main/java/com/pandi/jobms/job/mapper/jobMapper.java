package com.pandi.jobms.job.mapper;

import com.pandi.jobms.job.Job;
import com.pandi.jobms.job.dto.JobDTO;
import com.pandi.jobms.job.external.Company;
import com.pandi.jobms.job.external.Review;

import java.util.List;

public class jobMapper {
    public  static JobDTO mapToJobWithCompanyDto(
            Job job, Company company, List<Review> reviews){
        JobDTO jobDTO = new JobDTO();
        jobDTO.setId(job.getId());
        jobDTO.setTitle(job.getTitle());
        jobDTO.setDescription(job.getDescription());
        jobDTO.setLocation(job.getLocation());
        jobDTO.setMaxSalary(job.getMaxSalary());
        jobDTO.setMinSalary(job.getMinSalary());
        jobDTO.setCompany(company);
        jobDTO.setReview(reviews);

        return jobDTO;


    }
}
