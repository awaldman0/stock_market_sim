package service.market.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import service.market.exception.ApiError;
import service.market.exception.CompanyNotFoundException;
import service.market.exception.InvalidCompanyIdException;

@RestControllerAdvice
public class MarketExceptionHandler {
    @ExceptionHandler(CompanyNotFoundException.class)
    public ResponseEntity<ApiError> handleCompanyNotFound(CompanyNotFoundException ex) {
        return;
    }

    @ExceptionHandler(InvalidCompanyIdException.class)
    public ResponseEntity<ApiError> handleInvalidCompanyId(InvalidCompanyIdException ex) {
        return;
    }
}
