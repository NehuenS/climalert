package ar.edu.utn.frba.ddsi.climalert.service;

import ar.edu.utn.frba.ddsi.climalert.model.ClimaData;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Optional;

@Service
public class AlmacenamientoJsonService {

    private final String directorioAlmacenamiento;
    private final ObjectMapper objectMapper;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    public AlmacenamientoJsonService(@Value("${clima.directorio_almacenamiento}") String directorioAlmacenamiento) {
        this.directorioAlmacenamiento = directorioAlmacenamiento;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        crearDirectorioSiNoExiste();
    }

    private void crearDirectorioSiNoExiste() {
        try {
            Path path = Paths.get(directorioAlmacenamiento);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                System.out.println("Directorio de almacenamiento creado: " + directorioAlmacenamiento);
            }
        } catch (IOException e) {
            System.err.println("Error al crear directorio de almacenamiento: " + e.getMessage());
        }
    }

    public void guardarDatosClima(ClimaData datosClima) {
        try {
            String nombreArchivo = "current_" + LocalDateTime.now().format(formatter) + ".json";
            Path rutaArchivo = Paths.get(directorioAlmacenamiento, nombreArchivo);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(rutaArchivo.toFile(), datosClima);
            System.out.println("Datos climáticos guardados en: " + rutaArchivo);
        } catch (IOException e) {
            System.err.println("Error al guardar datos climáticos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Optional<ClimaData> obtenerUltimoDatoClima() {
        try {
            File directorio = new File(directorioAlmacenamiento);
            if (!directorio.exists() || !directorio.isDirectory()) {
                return Optional.empty();
            }

            File[] archivos = directorio.listFiles((dir, name) -> name.startsWith("current_") && name.endsWith(".json"));
            if (archivos == null || archivos.length == 0) {
                return Optional.empty();
            }

            File archivoMasReciente = obtenerArchivoMasReciente(archivos);
            ClimaData datosClima = objectMapper.readValue(archivoMasReciente, ClimaData.class);
            return Optional.of(datosClima);
        } catch (IOException e) {
            System.err.println("Error al leer último dato climático: " + e.getMessage());
            return Optional.empty();
        }
    }

    public void actualizarAlertaGenerada(ClimaData datosClima) {
        try {
            File directorio = new File(directorioAlmacenamiento);
            File[] archivos = directorio.listFiles((dir, name) -> name.startsWith("current_") && name.endsWith(".json"));
            
            if (archivos != null && archivos.length > 0) {
                File archivoMasReciente = obtenerArchivoMasReciente(archivos);
                objectMapper.writerWithDefaultPrettyPrinter().writeValue(archivoMasReciente, datosClima);
                System.out.println("Archivo actualizado con alerta generada: " + archivoMasReciente.getName());
            }
        } catch (IOException e) {
            System.err.println("Error al actualizar alerta generada: " + e.getMessage());
        }
    }

    private File obtenerArchivoMasReciente(File[] archivos) {
        return java.util.Arrays.stream(archivos)
                .filter(File::isFile)
                .max(Comparator.comparingLong(File::lastModified))
                .orElse(null);
    }
}
