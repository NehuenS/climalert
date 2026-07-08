package ar.edu.utn.frba.ddsi.climalert.service;

import ar.edu.utn.frba.ddsi.climalert.config.ClimaConfig;
import ar.edu.utn.frba.ddsi.climalert.model.ClimaResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ClimaExternoService {

    private final WebClient webClient;
    private final ClimaConfig climaConfig;

    @Autowired
    public ClimaExternoService(ClimaConfig climaConfig) {
        this.climaConfig = climaConfig;
        this.webClient = WebClient.builder()
                .baseUrl("https://api.weatherapi.com/v1")
                .build();
    }

    public ClimaResponse obtenerClimaActual() {
        String url = String.format("/current.json?q=%s&lang=%s&key=%s",
                climaConfig.getLugar(),
                climaConfig.getIdioma(),
                climaConfig.getApiKey());

        Mono<ClimaResponse> respuestaMono = webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(ClimaResponse.class);

        return respuestaMono.block();
    }
}
