package pl.wsb.szprycha.intake.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Brak klienta o podanym id; dzięki @ResponseStatus Spring odpowiada kodem 404 zamiast 500. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("Nie ma klienta o id " + id);
    }
}
