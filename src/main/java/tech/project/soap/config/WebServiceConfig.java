package tech.project.soap.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration(proxyBeanMethods = false)
public class WebServiceConfig {

    /**
     * Registra o MessageDispatcherServlet
     * @param applicationContext
     * @return
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "livros")
    public DefaultWsdl11Definition livrosWsdl(XsdSchema livrosSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("LivrosPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://biblioteca.com/livros");
        wsdl11Definition.setSchema(livrosSchema);
        return wsdl11Definition;
    }

    @Bean(name = "usuarios")
    public DefaultWsdl11Definition usuariosWsdl(XsdSchema usuariosSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("UsuariosPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://biblioteca.com/usuarios");
        wsdl11Definition.setSchema(usuariosSchema);
        return wsdl11Definition;
    }

    @Bean(name = "emprestimos")
    public DefaultWsdl11Definition emprestimosWsdl(XsdSchema emprestimosSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("EmprestimosPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://biblioteca.com/emprestimos");
        wsdl11Definition.setSchema(emprestimosSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema livrosSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schemas/livros.xsd"));
    }

    @Bean
    public XsdSchema usuariosSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schemas/usuarios.xsd"));
    }

    @Bean
    public XsdSchema emprestimosSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schemas/emprestimos.xsd"));
    }
}
