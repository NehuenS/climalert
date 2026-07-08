package ar.edu.utn.frba.ddsi.climalert.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ClimaData {

    private String lugar;

    private String region;

    private String pais;

    private Double latitud;

    private Double longitud;

    private String zonaHoraria;

    private String tiempoLocal;

    private LocalDateTime fechaConsulta;

    private Double temperaturaCelsius;

    private Integer esDia;

    private String condicionTexto;

    private String condicionIcono;

    private Integer condicionCodigo;

    private Double velocidadVientoKph;

    private Integer direccionVientoGrados;

    private String direccionViento;

    private Double presionMb;

    private Double precipitacionMm;

    private Integer humedad;

    private Integer nubosidad;

    private Double sensacionTermicaCelsius;

    private Double visibilidadKm;

    private Double indiceUv;

    private Double rafagaVientoKph;

    private Boolean alertaGenerada;

    public static ClimaData desdeRespuestaApi(ClimaResponse respuesta) {
        ClimaData datos = new ClimaData();
        datos.setLugar(respuesta.getUbicacion().getNombre());
        datos.setRegion(respuesta.getUbicacion().getRegion());
        datos.setPais(respuesta.getUbicacion().getPais());
        datos.setLatitud(respuesta.getUbicacion().getLatitud());
        datos.setLongitud(respuesta.getUbicacion().getLongitud());
        datos.setZonaHoraria(respuesta.getUbicacion().getZonaHoraria());
        datos.setTiempoLocal(respuesta.getUbicacion().getTiempoLocal());
        datos.setFechaConsulta(LocalDateTime.now());
        datos.setTemperaturaCelsius(respuesta.getClimaActual().getTemperaturaCelsius());
        datos.setEsDia(respuesta.getClimaActual().getEsDia());
        datos.setCondicionTexto(respuesta.getClimaActual().getCondicion().getTexto());
        datos.setCondicionIcono(respuesta.getClimaActual().getCondicion().getIcono());
        datos.setCondicionCodigo(respuesta.getClimaActual().getCondicion().getCodigo());
        datos.setVelocidadVientoKph(respuesta.getClimaActual().getVelocidadVientoKph());
        datos.setDireccionVientoGrados(respuesta.getClimaActual().getDireccionVientoGrados());
        datos.setDireccionViento(respuesta.getClimaActual().getDireccionViento());
        datos.setPresionMb(respuesta.getClimaActual().getPresionMb());
        datos.setPrecipitacionMm(respuesta.getClimaActual().getPrecipitacionMm());
        datos.setHumedad(respuesta.getClimaActual().getHumedad());
        datos.setNubosidad(respuesta.getClimaActual().getNubosidad());
        datos.setSensacionTermicaCelsius(respuesta.getClimaActual().getSensacionTermicaCelsius());
        datos.setVisibilidadKm(respuesta.getClimaActual().getVisibilidadKm());
        datos.setIndiceUv(respuesta.getClimaActual().getIndiceUv());
        datos.setRafagaVientoKph(respuesta.getClimaActual().getRafagaVientoKph());
        datos.setAlertaGenerada(false);
        return datos;
    }
}
