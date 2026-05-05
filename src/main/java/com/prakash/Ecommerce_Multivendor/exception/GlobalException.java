package com.prakash.Ecommerce_Multivendor.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalException {

	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidationExceptions(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error->{
			errors.put(error.getField(), error.getDefaultMessage());
			
			});
		
		Map<String, Object> response = new HashMap<>();
		response.put("Message", "Unable to Process Your Request");
		response.put("Status", "Failed");
		response.put("Errors", errors);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		
	}
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGenericException(Exception ex){
		
		Map<String, String> response = new HashMap<>();
		response.put("Result", "Failed");
		response.put("Message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		
	}
	
	
	
	@ExceptionHandler(SellerException.class)
	public ResponseEntity<ErrorDetails>  sellerExceptionHandler (SellerException se,WebRequest request){
		
		ErrorDetails errorDetails = new ErrorDetails();
		errorDetails.setError(se.getMessage());
		errorDetails.setDetails(request.getDescription(false));
		errorDetails.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDetails);
	}
	
	
	
	@ExceptionHandler(ProductException.class)
	public ResponseEntity<ErrorDetails>  productExceptionHandler (ProductException pe,WebRequest request){
		
		ErrorDetails errorDetails = new ErrorDetails();
		errorDetails.setError(pe.getMessage());
		errorDetails.setDetails(request.getDescription(false));
		errorDetails.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDetails);
	}
}
