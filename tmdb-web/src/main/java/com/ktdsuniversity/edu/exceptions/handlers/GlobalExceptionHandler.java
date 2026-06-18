package com.ktdsuniversity.edu.exceptions.handlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.ktdsuniversity.edu.exceptions.HelloSpringException;

@ControllerAdvice
public class GlobalExceptionHandler {
	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@ExceptionHandler(HelloSpringException.class)
	public String viewErrorPage(HelloSpringException hse, Model model) {
		
		logger.error(hse.getMessage(), hse);
		
		String message = hse.getMessage();
		model.addAttribute("errorMessage", message);
		
		String errorPage = hse.getErrorPage();
		
		
		Object modelData = hse.getObject();
		if (modelData != null) {
			model.addAttribute("errorData", modelData);
		}
		
		return errorPage;
		
	}
	@ExceptionHandler(RuntimeException.class)
	public String viewSystemErrorPage(RuntimeException re){
		logger.error(re.getMessage(), re);
		
		return "errors/500";
	}
}
