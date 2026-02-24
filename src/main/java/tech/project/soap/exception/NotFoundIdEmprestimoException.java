package tech.project.soap.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class NotFoundIdEmprestimoException extends RuntimeException {

  public NotFoundIdEmprestimoException(Long idEmprestimo) {

    super("Emprestimo com esse id" + idEmprestimo + " não foi encontrado");
    }
}
