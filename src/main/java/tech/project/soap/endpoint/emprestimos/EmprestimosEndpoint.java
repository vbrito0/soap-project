package tech.project.soap.endpoint.emprestimos;

import com.biblioteca.emprestimos.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import tech.project.soap.service.EmprestimoService;

@Endpoint
@RequiredArgsConstructor
public class EmprestimosEndpoint {


    public static final String NAMESPACE_URI = "http://biblioteca.com/emprestimos";
    private final EmprestimoService service;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RegistrarEmprestimoRequest")
    @ResponsePayload
    public RegistrarEmprestimoResponse  registrarEmprestimo(@RequestPayload RegistrarEmprestimoRequest request){
        Emprestimo emprestimo = service.registrarEmprestimo(request);

        RegistrarEmprestimoResponse response = new RegistrarEmprestimoResponse();
        response.setEmprestimo(emprestimo);
        response.setMensagem("Emprestimo criado com sucesso, Por favor devolver dentre 14 dias!");

        return response;
    }


    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RegistrarDevolucaoRequest")
    @ResponsePayload
    public RegistrarDevolucaoResponse registrarDevolucao(@RequestPayload RegistrarDevolucaoRequest request){
        return service.registrarDevolucao(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ConsultarHistoricoRequest")
    @ResponsePayload
    public ConsultarHistoricoResponse consultarHistorico(@RequestPayload ConsultarHistoricoRequest request){
        return service.consultarHistorico(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListarEmprestimosAtivosRequest")
    @ResponsePayload
    public ListarEmprestimosAtivosResponse listarEmprestimosAtivos(@RequestPayload ListarEmprestimosAtivosRequest request){
        return service.listarEmprestimosAtivos();
    }

}
