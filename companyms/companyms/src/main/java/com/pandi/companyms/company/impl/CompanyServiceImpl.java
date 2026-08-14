package com.pandi.companyms.company.impl;


import com.pandi.companyms.company.Company;
import com.pandi.companyms.company.CompanyRepository;
import com.pandi.companyms.company.CompanyService;
import com.pandi.companyms.company.clients.ReviewClient;
import com.pandi.companyms.company.dto.ReviewMessage;
import jakarta.ws.rs.NotFoundException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

	private CompanyRepository crp;
	private ReviewClient reviewClient;


	public CompanyServiceImpl(CompanyRepository crp,ReviewClient reviewClient) {
		this.crp = crp;
		this.reviewClient=reviewClient;
	}

	@Override
	public List<Company> getAllCompanies() {
		// TODO Auto-generated method stub
		return crp.findAll();
	}

	@Override
	public boolean updateCompany(Company company, Long id) {
		// TODO Auto-generated method stub
		Optional<Company> cOp= crp.findById(id);
		if(cOp.isPresent()) {
			Company c= cOp.get();
			c.setId(id);
			c.setName(company.getName());
			c.setDescription(company.getDescription());
			crp.save(c);
			return true;
		}
		return false;
	}

	@Override
	public void createCompany(Company company) {
		// TODO Auto-generated method stub
		crp.save(company);
	}

	@Override
	public boolean deleteCompany(Long id) {
		if(crp.existsById(id)) {
			crp.deleteById(id);
			return true;
		}
		return false;
	}
	
	@Override
	public Company getCompanyById(Long id) {
		return crp.findById(id).orElse(null);
	}

	@Override
	public void updateCompanyRating(ReviewMessage reviewMessage) {
		System.out.println(reviewMessage.getDescription());
		Company company=crp.findById(reviewMessage.getCompanyId()).orElseThrow(() -> new NotFoundException(
				"Company not found " + reviewMessage.getCompanyId()));
		double averageRating = reviewClient.getAverageRatingForCompany(reviewMessage.getCompanyId());
		company.setRating(averageRating);
		crp.save(company);




	}


}
