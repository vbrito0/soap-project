package tech.project.soap.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class DatatypeConfigurationException extends RuntimeException {

    public DatatypeConfigurationException(String message) {
        super("Erro ao converter XMLGregorianCalendar - " + message);
    }
}
