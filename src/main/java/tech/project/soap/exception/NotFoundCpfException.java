package tech.project.soap.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class NotFoundCpfException extends RuntimeException {

    public NotFoundCpfException(String cpf) {
        super("Usuário com cpf " + cpf + " não encontrado");
    }
}
