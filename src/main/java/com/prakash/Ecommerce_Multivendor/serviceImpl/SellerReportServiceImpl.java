package com.prakash.Ecommerce_Multivendor.serviceImpl;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.SellerReport;
import com.prakash.Ecommerce_Multivendor.repository.SellerReportRepository;
import com.prakash.Ecommerce_Multivendor.service.SellerReportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SellerReportServiceImpl implements SellerReportService {
	
	private final SellerReportRepository sellerReportRepository;
	
	@Override
	public SellerReport getSellerReport(Seller seller) throws Exception {
		
		SellerReport sr = sellerReportRepository.findBySellerId(seller.getId());
		
		if(sr == null) {
			
			SellerReport newReport = new SellerReport();
			
			newReport.setSeller(seller);
			
			return sellerReportRepository.save(newReport);
		}
		
		 
		return sr;
	}

	@Override
	public SellerReport updateSellerReport(SellerReport sellerReport) throws Exception {
		
		return sellerReportRepository.save(sellerReport);
	}

}
