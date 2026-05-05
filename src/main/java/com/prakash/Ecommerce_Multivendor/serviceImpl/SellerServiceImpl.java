package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.congif.JwtProvider;
import com.prakash.Ecommerce_Multivendor.domain.AccountStatus;
import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;
import com.prakash.Ecommerce_Multivendor.entity.Address;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.exception.SellerException;
import com.prakash.Ecommerce_Multivendor.repository.AddressRepository;
import com.prakash.Ecommerce_Multivendor.repository.SellerRepository;
import com.prakash.Ecommerce_Multivendor.service.SellerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService{
	
	private final SellerRepository sellerRepository;
	private final JwtProvider jwtProvider;
	private final PasswordEncoder passwordEncoder;
	private final AddressRepository addressRepository;
	
	
	
	@Override
	public Seller getSellerProfile(String jwt) throws Exception {
		
		String email = jwtProvider.getEmailFromJwtToken(jwt);
		
		
		
		return this.getSellerByEmail(email);
	}

	@Override
	public Seller createSeller(Seller seller) throws Exception {
		
		Seller sellerExists = sellerRepository.findByEmail(seller.getEmail());
		
		if(sellerExists==null) {
			throw new Exception("seller already exists,used different email  ");
		}
		
		Address savedAddress = addressRepository.save(seller.getPickUpAddress());
		
		Seller newSeller = new Seller();
		
		newSeller.setEmail(seller.getEmail());
		newSeller.setPassword(passwordEncoder.encode(seller.getPassword()));
		newSeller.setSellerName(seller.getSellerName());
		newSeller.setMobile(seller.getMobile());
		newSeller.setPickUpAddress(seller.getPickUpAddress());
		newSeller.setGSTIN(seller.getGSTIN());
		newSeller.setRole(USER_ROLE.ROLE_SELLER);
		newSeller.setBankDetails(seller.getBankDetails());
		newSeller.setBusinessDetails(seller.getBusinessDetails());
		
		Seller save = sellerRepository.save(newSeller);
		
		
		return save;
	}

	@Override
	public Seller getSellerById(Long id) throws SellerException {
		
		return sellerRepository.findById(id).orElseThrow(()-> new SellerException ("seller not found with id - " + id));
		 
		  
	} 

	@Override
	public Seller getSellerByEmail(String email) throws Exception {
		
		Seller seller = sellerRepository.findByEmail(email);
		
		if(seller ==null) {
			throw new Exception("Seller not found....!");
			
		}
		
		return seller;
	}

	@Override
	public List<Seller> getAllSellers(AccountStatus status) {
		
		return sellerRepository.findByAccountStatus(status);
	}

	@Override
	public Seller updateSeller(Long id, Seller seller) throws Exception {
		
		
		Seller existingSeller = sellerRepository.findById(id)
				.orElseThrow(()-> new Exception("Seller not found with id - " + id));
		
		
		if(seller.getSellerName() !=null) {
			existingSeller.setSellerName(seller.getSellerName());
		}
		
		if(seller.getMobile() !=null) {
			existingSeller.setMobile(seller.getMobile());
		}
		
		if(seller.getEmail() !=null) {
			existingSeller.setEmail(seller.getEmail());
		}
		
		if(seller.getBusinessDetails() !=null 
				&& seller.getBusinessDetails().getBusinessName() !=null) {
			
			existingSeller.getBusinessDetails().setBusinessName(seller.getBusinessDetails().getBusinessName());
		}
		
		
		if(seller.getBankDetails() != null
				&& seller.getBankDetails().getAccountHolderName() !=null
				&& seller.getBankDetails().getAccountNumber() !=null
				&& seller.getBankDetails().getIfscCode() !=null
				 
				) {
			
			existingSeller.getBankDetails().setAccountHolderName(seller.getBankDetails().getAccountHolderName());
			existingSeller.getBankDetails().setAccountNumber(seller.getBankDetails().getAccountNumber());
			existingSeller.getBankDetails().setIfscCode(seller.getBankDetails().getIfscCode());
			
		}
		
		if(seller.getPickUpAddress() !=null 
				&& seller.getPickUpAddress().getAddress()!=null
				&& seller.getPickUpAddress().getMobile()!=null
				&& seller.getPickUpAddress().getCity()!=null
				&& seller.getPickUpAddress().getState()!=null) 
		
		{
			
			existingSeller.getPickUpAddress().setAddress(seller.getPickUpAddress().getAddress());
			existingSeller.getPickUpAddress().setMobile(seller.getPickUpAddress().getMobile());
			existingSeller.getPickUpAddress().setCity(seller.getPickUpAddress().getCity());
			existingSeller.getPickUpAddress().setState(seller.getPickUpAddress().getState());
			existingSeller.getPickUpAddress().setPincode(seller.getPickUpAddress().getPincode());
			
		}
		
		if(seller.getGSTIN()!=null) {
			existingSeller.setGSTIN(seller.getGSTIN());
		}
		
		
		
		return sellerRepository.save(existingSeller);
	}

	@Override
	public void deleteSeller(Long id) throws Exception {
		
		Seller seller = getSellerById(id);
		sellerRepository.delete(seller);
	}

	@Override
	public Seller verifyEmail(String email, String otp) throws Exception {
		
		Seller seller = getSellerByEmail(email);
		seller.setEmailVerified(true);
		
		return sellerRepository.save(seller);
	} 

	@Override
	public Seller updateSellerAccountStatus(Long sellerId, AccountStatus status) throws Exception {
		
		Seller seller = getSellerById(sellerId);
		seller.setAccountStatus(status);
		
		return sellerRepository.save(seller); 
	}

}
