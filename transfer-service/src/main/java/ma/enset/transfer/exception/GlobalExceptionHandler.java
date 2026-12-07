
package ma.enset.transfer.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.concurrent.CompletionException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erreur métier : création d'un virement invalide
    @ExceptionHandler(InvalidTransferException.class)
    public ResponseEntity<Map<String, String>> handleInvalidTransfer(
            InvalidTransferException exception) {

        return ResponseEntity.badRequest()
                .body(Map.of("error", exception.getMessage()));
    }

    // Erreur métier : transition de statut interdite
    @ExceptionHandler(InvalidTransferStatusException.class)
    public ResponseEntity<Map<String, String>> handleInvalidTransferStatus(
            InvalidTransferStatusException exception) {

        return ResponseEntity.badRequest()
                .body(Map.of("error", exception.getMessage()));
    }

    // Erreur de validation des DTO (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + " : " + error.getDefaultMessage())
                .findFirst()
                .orElse("Données invalides");

        return ResponseEntity.badRequest()
                .body(Map.of("error", message));
    }

    // Gestion des exceptions enveloppées par CommandGateway / QueryGateway
    @ExceptionHandler(CompletionException.class)
    public ResponseEntity<Map<String, String>> handleCompletion(
            CompletionException exception) {

        Throwable cause = exception;

        // Remonter la chaîne des causes
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }

        if (cause instanceof InvalidTransferException ||
                cause instanceof InvalidTransferStatusException) {

            return ResponseEntity.badRequest()
                    .body(Map.of("error", cause.getMessage()));
        }

        return ResponseEntity.internalServerError()
                .body(Map.of("error", "Une erreur interne est survenue"));
    }

    // Gestion des autres erreurs inattendues
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(
            Exception exception) {

        return ResponseEntity.internalServerError()
                .body(Map.of("error", "Une erreur interne est survenue"));
    }
}
