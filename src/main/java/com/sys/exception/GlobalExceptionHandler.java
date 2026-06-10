package com.sys.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
 * L'annotation @RestControllerAdvice
 * rende la classe in grado di porsi
 * in ascolto su eventuali eccezioni che si verifichino
 * all'interno delle Classi @RestController e di lanciarle
 * qualora vengano rilevate
 */

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	/*
	 * L'annotation @ExceptionHandler serve a chiedere
	 * a questo Listener, nel caso in cui venga rilevata
	 * l'eccezione specificata, di invocare il metodo
	 * sottostante
	 * 
	 * Il metodo sottostante, una volta invocato,
	 * ritorna un oggetto ErrorMessage, l'oggetto
	 * viene convertito da Spring in un JSON che conterrà
	 * - il timestamp dell'eccezione
	 * - lo status code che vogliamo inserire nel json di risposta
	 * - un messaggio di errore
	 */
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorMessage handleValidationException(MethodArgumentNotValidException ex) {

       
        return new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
               "validation failed caused by bad size - vatNumber must be of 11 characters"
        );
    }
	
	

}
