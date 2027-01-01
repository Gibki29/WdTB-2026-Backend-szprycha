package pl.wsb.szprycha.intake.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Brak zgłoszenia o podanym id; dzięki @ResponseStatus Spring odpowiada kodem 404 zamiast 500. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class RepairOrderNotFoundException extends RuntimeException {

    public RepairOrderNotFoundException(Long id) {
        super("Nie ma zgłoszenia o id " + id);
    }
}
