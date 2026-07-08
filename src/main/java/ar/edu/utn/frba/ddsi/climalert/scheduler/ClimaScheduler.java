package ar.edu.utn.frba.ddsi.climalert.scheduler;

import ar.edu.utn.frba.ddsi.climalert.model.ClimaData;
import ar.edu.utn.frba.ddsi.climalert.model.ClimaResponse;
import ar.edu.utn.frba.ddsi.climalert.service.AlmacenamientoJsonService;
import ar.edu.utn.frba.ddsi.climalert.service.ClimaExternoService;
import ar.edu.utn.frba.ddsi.climalert.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClimaScheduler {

    private final ClimaExternoService climaExternoService;
    private final AlmacenamientoJsonService almacenamientoJsonService;
    private final NotificacionService notificacionService;

    @Autowired
    public ClimaScheduler(ClimaExternoService climaExternoService,
                          AlmacenamientoJsonService almacenamientoJsonService,
                          NotificacionService notificacionService) {
        this.climaExternoService = climaExternoService;
        this.almacenamientoJsonService = almacenamientoJsonService;
        this.notificacionService = notificacionService;
    }

    @Scheduled(fixedRate = 300000)
    public void obtenerDatosClima() {
        try {
            System.out.println("Obteniendo datos climáticos de WeatherAPI...");
            ClimaResponse respuesta = climaExternoService.obtenerClimaActual();
            
            if (respuesta != null) {
                ClimaData datosClima = ClimaData.desdeRespuestaApi(respuesta);
                almacenamientoJsonService.guardarDatosClima(datosClima);
                System.out.println("Datos climáticos guardados exitosamente. Temperatura: " + 
                    datosClima.getTemperaturaCelsius() + "°C, Humedad: " + datosClima.getHumedad() + "%");
            } else {
                System.out.println("No se pudo obtener la respuesta del servicio de clima");
            }
        } catch (Exception e) {
            System.err.println("Error al obtener datos climáticos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Scheduled(fixedRate = 60000)
    public void analizarAlertas() {
        try {
            Optional<ClimaData> ultimoDatoOpt = almacenamientoJsonService.obtenerUltimoDatoClima();
            
            if (ultimoDatoOpt.isPresent()) {
                ClimaData ultimoDato = ultimoDatoOpt.get();
                
                if (!ultimoDato.getAlertaGenerada()) {
                    boolean alertaTemperatura = ultimoDato.getTemperaturaCelsius() > 35;
                    boolean alertaHumedad = ultimoDato.getHumedad() > 60;
                    
                    if (alertaTemperatura || alertaHumedad) {
                        System.out.println("ALERTA DETECTADA - Temperatura: " + ultimoDato.getTemperaturaCelsius() + 
                            "°C, Humedad: " + ultimoDato.getHumedad() + "%");
                        
                        notificacionService.enviarAlertaClimatica(ultimoDato);
                        
                        ultimoDato.setAlertaGenerada(true);
                        almacenamientoJsonService.actualizarAlertaGenerada(ultimoDato);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al analizar alertas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
