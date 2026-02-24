package tech.project.soap.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class NotFoundIsbnException extends RuntimeException {

    public NotFoundIsbnException(String isbn) {
        super("Livro com ISBN " + isbn + " não encotrado");
    }
}
