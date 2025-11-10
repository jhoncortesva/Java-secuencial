import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Sistema de Atención de Solicitudes Secuencial
 * Procesa solicitudes una por una, midiendo el tiempo total de ejecución
 */
public class secuencial {
    
    // Clase que representa una solicitud
    static class Solicitud {
        private int id;
        private String descripcion;
        private int tiempoProcesamientoMs; // Tiempo simulado en milisegundos
        
        public Solicitud(int id, String descripcion, int tiempoProcesamientoMs) {
            this.id = id;
            this.descripcion = descripcion;
            this.tiempoProcesamientoMs = tiempoProcesamientoMs;
        }
        
        public int getId() {
            return id;
        }
        
        public String getDescripcion() {
            return descripcion;
        }
        
        public int getTiempoProcesamientoMs() {
            return tiempoProcesamientoMs;
        }
        
        @Override
        public String toString() {
            return String.format("Solicitud #%d: %s (Tiempo: %dms)", 
                               id, descripcion, tiempoProcesamientoMs);
        }
    }
    
    // Método para procesar una solicitud
    private static void procesarSolicitud(Solicitud solicitud) {
        System.out.println("   Procesando: " + solicitud);
        try {
            // Simular el tiempo de procesamiento
            Thread.sleep(solicitud.getTiempoProcesamientoMs());
            System.out.println("   Completada: Solicitud #" + solicitud.getId());
        } catch (InterruptedException e) {
            System.err.println("   Error al procesar solicitud #" + solicitud.getId());
            Thread.currentThread().interrupt();
        }
    }
    
    // Método principal que procesa todas las solicitudes secuencialmente
    public static long procesarSolicitudesSecuencial(List<Solicitud> solicitudes) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("INICIANDO PROCESAMIENTO SECUENCIAL");
        System.out.println("=".repeat(60));
        System.out.println("Total de solicitudes: " + solicitudes.size());
        System.out.println("=".repeat(60) + "\n");
        
        // Medir tiempo de inicio
        long tiempoInicio = System.currentTimeMillis();
        
        // Procesar cada solicitud secuencialmente (una tras otra)
        for (int i = 0; i < solicitudes.size(); i++) {
            System.out.println("► Solicitud " + (i + 1) + " de " + solicitudes.size());
            procesarSolicitud(solicitudes.get(i));
            System.out.println();
        }
        
        // Medir tiempo de finalización
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;
        
        return tiempoTotal;
    }
    
    // Método para generar solicitudes de ejemplo
    private static List<Solicitud> generarSolicitudes(int cantidad) {
        List<Solicitud> solicitudes = new ArrayList<>();
        Random random = new Random();
        
        String[] descripciones = {
            "Consulta de información",
            "Actualización de datos",
            "Registro de usuario",
            "Generación de reporte",
            "Validación de documentos",
            "Procesamiento de pago",
            "Envío de notificación",
            "Cálculo de estadísticas"
        };
        
        for (int i = 1; i <= cantidad; i++) {
            String descripcion = descripciones[random.nextInt(descripciones.length)];
            // Tiempo aleatorio entre 500ms y 2000ms
            int tiempo = 500 + random.nextInt(1501);
            solicitudes.add(new Solicitud(i, descripcion, tiempo));
        }
        
        return solicitudes;
    }
    
    // Método principal
    public static void main(String[] args) {
        System.out.println("\n" + "".repeat(60));
        System.out.println("  SISTEMA DE ATENCIÓN DE SOLICITUDES SECUENCIAL  █");
        System.out.println("".repeat(60));
        
        // Generar solicitudes de prueba (puedes cambiar la cantidad)
        int numeroDeSolicitudes = 5;
        List<Solicitud> solicitudes = generarSolicitudes(numeroDeSolicitudes);
        
        // Mostrar solicitudes generadas
        System.out.println("\n📋 Solicitudes generadas:");
        System.out.println("-".repeat(60));
        int tiempoTotalEsperado = 0;
        for (Solicitud s : solicitudes) {
            System.out.println(s);
            tiempoTotalEsperado += s.getTiempoProcesamientoMs();
        }
        System.out.println("-".repeat(60));
        System.out.println("  Tiempo total esperado: " + tiempoTotalEsperado + "ms (" + 
                         String.format("%.2f", tiempoTotalEsperado / 1000.0) + " segundos)");
        
        // Procesar solicitudes secuencialmente
        long tiempoTotal = procesarSolicitudesSecuencial(solicitudes);
        
        // Mostrar resultados
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROCESAMIENTO COMPLETADO");
        System.out.println("=".repeat(60));
        System.out.println(" Todas las solicitudes fueron procesadas exitosamente");
        System.out.println(" TIEMPO TOTAL MEDIDO: " + tiempoTotal + "ms (" + 
                         String.format("%.2f", tiempoTotal / 1000.0) + " segundos)");
        System.out.println("  Tiempo esperado: " + tiempoTotalEsperado + "ms");
        System.out.println(" Solicitudes procesadas: " + solicitudes.size());
        System.out.println(" Tiempo promedio por solicitud: " + 
                         String.format("%.2f", tiempoTotal / (double)solicitudes.size()) + "ms");
        System.out.println("=".repeat(60) + "\n");
    }
}