package com.iits.main.exception;

 
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

	//If we added thymeleaf then
	 @ExceptionHandler(EmployeeNotFoundException.class)
	    public ModelAndView handleEmployeeNotFound(EmployeeNotFoundException ex) {

	        ModelAndView mv = new ModelAndView();
	        mv.setViewName("error");  
	        mv.addObject("errorMessage", ex.getMessage());
	        
	        return mv;
	    }
	 
	/*
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleEmployeeNotFound(EmployeeNotFoundException ex) {
	    Map<String, String> body = new HashMap<>();
	    body.put("error", ex.getMessage());
	    return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
	}*/
}

