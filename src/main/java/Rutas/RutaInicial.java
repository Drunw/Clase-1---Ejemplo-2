package Rutas;
import org.apache.camel.builder.RouteBuilder;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("file:data/inbox?noop=true")
                .log("Archivo antes de transformarlo: ${body}")
                .transform().simple("Archivo procesado: ${file:name}")
                .to("file:data/outbox");

    }
}

