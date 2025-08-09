package com.pristine.dropify.advice;

import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.exception.CommonException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.MalformedJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle JWT expired token
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleExpiredJwt(ExpiredJwtException ex) {
        return buildResponse("Token expired", HttpStatus.UNAUTHORIZED);
    }

    // Handle JWT invalid signature
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleInvalidSignature(SignatureException ex) {
        return buildResponse("Invalid JWT signature", HttpStatus.UNAUTHORIZED);
    }

    // Handle malformed JWT
    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleMalformedJwt(MalformedJwtException ex) {
        return buildResponse("Malformed JWT token", HttpStatus.BAD_REQUEST);
    }

    // Handle access denied (403)
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleAccessDenied(AccessDeniedException ex) {
        return buildResponse("Access Denied", HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(CommonException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleCommonException(CommonException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Fallback for any other exception
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<CommonResponse<Map<String, String>>> handleGenericException(Exception ex) {
//        return buildResponse("Internal Server Error: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//    }

    private ResponseEntity<CommonResponse<Map<String, String>>> buildResponse(String message, HttpStatus status) {
        Map<String, String> errorBody = new HashMap<>();
        errorBody.put("error", message);
        errorBody.put("status", String.valueOf(status.value()));
        return new ResponseEntity<>(new CommonResponse<>(false, message, errorBody, status), status);
    }
}
