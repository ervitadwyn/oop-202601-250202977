package id.ac.upb.asetpinjam.api.error;

import java.util.HashMap;
import java.util.Map;

import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
/**
 * Minggu 12-13: satu tempat memetakan exception ke respons HTTP berbentuk KesalahanApi.
 *
 * <p>Pemetaan yang diuji:
 * AsetTidakDitemukanException -> 404; AsetSudahAdaException -> 409;
 * MethodArgumentNotValidException (validasi @Valid) -> 400 dengan "kesalahan" berisi pesan per field;
 * IllegalArgumentException (mis. dari AsetFactory) -> 400.
 *
 * <p>TODO: tambahkan metode @ExceptionHandler untuk masing-masing.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiAsetTidakDitemukan(
            AsetTidakDitemukanException exception) {

        KesalahanApi kesalahan = new KesalahanApi(
                HttpStatus.NOT_FOUND.value(),
                exception.getMessage(),
                Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(kesalahan);
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<KesalahanApi> tanganiAsetSudahAda(
            AsetSudahAdaException exception) {

        KesalahanApi kesalahan = new KesalahanApi(
                HttpStatus.CONFLICT.value(),
                exception.getMessage(),
                Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(kesalahan);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<KesalahanApi> tanganiValidasi(
            MethodArgumentNotValidException exception) {

        Map<String, String> detailKesalahan = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(error ->
                detailKesalahan.put(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );

        KesalahanApi kesalahan = new KesalahanApi(
                HttpStatus.BAD_REQUEST.value(),
                "Validasi gagal",
                detailKesalahan
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(kesalahan);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumenTidakValid(
            IllegalArgumentException exception) {

        KesalahanApi kesalahan = new KesalahanApi(
                HttpStatus.BAD_REQUEST.value(),
                exception.getMessage(),
                Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(kesalahan);
    }
}