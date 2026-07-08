package ar.edu.utn.frba.ddsi.climalert.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClimaConfig {

    @Value("${clima.lugar}")
    private String lugar;

    @Value("${clima.idioma}")
    private String idioma;

    @Value("${clima.api_key}")
    private String apiKey;

    @Value("${clima.destinatarios}")
    private String destinatarios;

    public String getLugar() {
        return lugar;
    }

    public String getIdioma() {
        return idioma;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getDestinatarios() {
        return destinatarios;
    }
}
