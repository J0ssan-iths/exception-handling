package se.iths.josefine.exceptionhandling;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandling {
    @ExceptionHandler(ResourceNotFoundException.class)
    public String handlerResourceNotFoundException(ResourceNotFoundException ex, Model model) {
        model.addAttribute("Error message", ex.getMessage());
        return "error-404";
    }

    @ExceptionHandler(Exception.class)
    public String handlerException(Exception ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "";
    }
}
