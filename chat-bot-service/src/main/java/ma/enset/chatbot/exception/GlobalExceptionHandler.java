package ma.enset.chatbot.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erreur lors du traitement d'une conversation
    @ExceptionHandler(ChatException.class)
    public ResponseEntity<Map<String, String>> handleChatException(
            ChatException exception) {

        return ResponseEntity.internalServerError()
                .body(
                        Map.of(
                                "error",
                                exception.getMessage()
                        )
                );
    }

    // Erreur de validation du DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + " : " + error.getDefaultMessage()
                )
                .findFirst()
                .orElse("Données invalides");

        return ResponseEntity.badRequest()
                .body(Map.of("error", message));
    }

    // Erreurs inattendues
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(
            Exception exception) {

        return ResponseEntity.internalServerError()
                .body(
                        Map.of(
                                "error",
                                "Une erreur interne est survenue"
                        )
                );
    }
}