package tech.project.soap.endpoint.livros;

import com.biblioteca.livros.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import tech.project.soap.service.LivroService;

import java.util.List;

@Endpoint
@RequiredArgsConstructor
public class LivroEndpoint {

    private static final String NAMESPACE_URI = "http://biblioteca.com/livros";
    private final LivroService service;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CadastrarLivroRequest")
    @ResponsePayload
    public CadastrarLivroResponse cadastrarLivro(@RequestPayload CadastrarLivroRequest request){

        Livro livro = service.cadastrarLivro(request);

        CadastrarLivroResponse response = new CadastrarLivroResponse();
        response.setLivro(livro);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ConsultarLivroPorIsbnRequest")
    @ResponsePayload
    public ConsultarLivroPorIsbnResponse consultarLivroPorIsbn(@RequestPayload ConsultarLivroPorIsbnRequest request){

        Livro livro = service.consultarLivroPorIsbn(request);

        ConsultarLivroPorIsbnResponse response = new ConsultarLivroPorIsbnResponse();
        response.setLivro(livro);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListarLivrosDisponiveisRequest")
    @ResponsePayload
    public ListarLivrosDisponiveisResponse listarLivrosDisponiveis(){

        List<Livro> livro = service.listarDisponiveis();

        ListarLivrosDisponiveisResponse response = new ListarLivrosDisponiveisResponse();
        response.getLivros().addAll(livro);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AtualizarInfoLivroRequest")
    @ResponsePayload
    public AtualizarInfoLivroResponse atualizarInfoLivro(@RequestPayload AtualizarInfoLivroRequest  request){

        Livro livro = service.atualizarInfoLivro(request);

        AtualizarInfoLivroResponse response = new AtualizarInfoLivroResponse();
        response.setLivro(livro);

        return response;
    }
}
