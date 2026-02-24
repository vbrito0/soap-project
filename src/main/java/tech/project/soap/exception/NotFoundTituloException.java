package tech.project.soap.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class NotFoundTituloException extends RuntimeException {

    public NotFoundTituloException(String titulo) {
        super("Livro com Titulo " + titulo + " não foi encontrado");
    }
}
