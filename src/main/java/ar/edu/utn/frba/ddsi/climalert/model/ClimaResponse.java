package ar.edu.utn.frba.ddsi.climalert.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ClimaResponse {

    @JsonProperty("location")
    private Ubicacion ubicacion;

    @JsonProperty("current")
    private ClimaActual climaActual;

    @Data
    public static class Ubicacion {
        @JsonProperty("name")
        private String nombre;

        @JsonProperty("region")
        private String region;

        @JsonProperty("country")
        private String pais;

        @JsonProperty("lat")
        private Double latitud;

        @JsonProperty("lon")
        private Double longitud;

        @JsonProperty("tz_id")
        private String zonaHoraria;

        @JsonProperty("localtime_epoch")
        private Long epocaTiempoLocal;

        @JsonProperty("localtime")
        private String tiempoLocal;
    }

    @Data
    public static class ClimaActual {
        @JsonProperty("last_updated_epoch")
        private Long epocaUltimaActualizacion;

        @JsonProperty("last_updated")
        private String ultimaActualizacion;

        @JsonProperty("temp_c")
        private Double temperaturaCelsius;

        @JsonProperty("is_day")
        private Integer esDia;

        @JsonProperty("condition")
        private Condicion condicion;

        @JsonProperty("wind_kph")
        private Double velocidadVientoKph;

        @JsonProperty("wind_degree")
        private Integer direccionVientoGrados;

        @JsonProperty("wind_dir")
        private String direccionViento;

        @JsonProperty("pressure_mb")
        private Double presionMb;

        @JsonProperty("precip_mm")
        private Double precipitacionMm;

        @JsonProperty("humidity")
        private Integer humedad;

        @JsonProperty("cloud")
        private Integer nubosidad;

        @JsonProperty("feelslike_c")
        private Double sensacionTermicaCelsius;

        @JsonProperty("vis_km")
        private Double visibilidadKm;

        @JsonProperty("uv")
        private Double indiceUv;

        @JsonProperty("gust_kph")
        private Double rafagaVientoKph;
    }

    @Data
    public static class Condicion {
        @JsonProperty("text")
        private String texto;

        @JsonProperty("icon")
        private String icono;

        @JsonProperty("code")
        private Integer codigo;
    }
}
