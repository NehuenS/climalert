package ar.edu.utn.frba.ddsi.climalert.service;

import ar.edu.utn.frba.ddsi.climalert.config.ClimaConfig;
import ar.edu.utn.frba.ddsi.climalert.model.ClimaData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private final JavaMailSender mailSender;
    private final ClimaConfig climaConfig;

    @Autowired
    public NotificacionService(JavaMailSender mailSender, ClimaConfig climaConfig) {
        this.mailSender = mailSender;
        this.climaConfig = climaConfig;
    }

    public void enviarAlertaClimatica(ClimaData datosClima) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(climaConfig.getDestinatarios().split(","));
        mensaje.setSubject("ALERTA CLIMÁTICA - Condiciones peligrosas detectadas");
        mensaje.setText(generarCuerpoMensaje(datosClima));

        mailSender.send(mensaje);
        System.out.println("Alerta climática enviada por correo electrónico a: " + climaConfig.getDestinatarios());
    }

    private String generarCuerpoMensaje(ClimaData datosClima) {
        StringBuilder sb = new StringBuilder();
        sb.append("ALERTA CLIMÁTICA\n");
        sb.append("================\n\n");
        sb.append("Se han detectado condiciones climáticas peligrosas en ").append(datosClima.getLugar()).append("\n\n");
        sb.append("UBICACIÓN\n");
        sb.append("---------\n");
        sb.append("Lugar: ").append(datosClima.getLugar()).append("\n");
        sb.append("Región: ").append(datosClima.getRegion()).append("\n");
        sb.append("País: ").append(datosClima.getPais()).append("\n");
        sb.append("Coordenadas: ").append(datosClima.getLatitud()).append(", ").append(datosClima.getLongitud()).append("\n\n");
        sb.append("CONDICIONES DE ALERTA\n");
        sb.append("---------------------\n");
        if (datosClima.getTemperaturaCelsius() > 35) {
            sb.append("Temperatura superior a 35°C: ").append(datosClima.getTemperaturaCelsius()).append("°C\n");
        }
        if (datosClima.getHumedad() > 60) {
            sb.append("Humedad superior al 60%: ").append(datosClima.getHumedad()).append("%\n");
        }
        sb.append("\nPor favor, tome las medidas de precaución necesarias.\n\n");
        sb.append("CONDICIONES ACTUALES\n");
        sb.append("--------------------\n");
        sb.append("Temperatura: ").append(datosClima.getTemperaturaCelsius()).append("°C\n");
        sb.append("Sensación térmica: ").append(datosClima.getSensacionTermicaCelsius()).append("°C\n");
        sb.append("Humedad: ").append(datosClima.getHumedad()).append("%\n");
        sb.append("Condición: ").append(datosClima.getCondicionTexto()).append("\n");
        sb.append("Velocidad del viento: ").append(datosClima.getVelocidadVientoKph()).append(" km/h\n");
        sb.append("Dirección del viento: ").append(datosClima.getDireccionViento()).append("\n");
        sb.append("Presión: ").append(datosClima.getPresionMb()).append(" mb\n");
        sb.append("Precipitación: ").append(datosClima.getPrecipitacionMm()).append(" mm\n");
        sb.append("Nubosidad: ").append(datosClima.getNubosidad()).append("%\n");
        sb.append("Visibilidad: ").append(datosClima.getVisibilidadKm()).append(" km\n");
        sb.append("Índice UV: ").append(datosClima.getIndiceUv()).append("\n");
        sb.append("Hora local: ").append(datosClima.getTiempoLocal()).append("\n");
        sb.append("Fecha de consulta: ").append(datosClima.getFechaConsulta()).append("\n\n");
        return sb.toString();
    }
}
