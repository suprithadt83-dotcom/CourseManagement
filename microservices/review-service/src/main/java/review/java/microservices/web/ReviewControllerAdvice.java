
package review.java.microservices.web;

import review.java.microservices.domain.ReviewNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;



import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ReviewControllerAdvice {
	
	 @ExceptionHandler(ReviewNotFoundException.class)
	    @ResponseStatus(HttpStatus.NOT_FOUND)
	    String courseNotFoundHandler(ReviewNotFoundException ex) {
	        return ex.getMessage();
	    }
	 
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    @ResponseStatus(HttpStatus.BAD_REQUEST)
	    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
	        Map<String, String> errorsMap = new HashMap<>();
	        ex.getBindingResult().getAllErrors().forEach(error -> {
	            String fieldName = ((FieldError) error).getField();
	            String errorMessage = error.getDefaultMessage();
	            errorsMap.put(fieldName, errorMessage);
	        });
	        return errorsMap;
	    }

  
}




