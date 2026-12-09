package coopetica.logica;

import coopetica.modelo.Asociado;
import coopetica.modelo.Prestamo;
import coopetica.modelo.Sucursal;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
*
* Arma los textos de los reportes y los guarda en el archivo que elija la persona.
* Solo usa Asociado, Sucursal y Prestamo como parámetros: es una dependencia.
* @author Fabiola
*/

public class GeneradorReportes {
/**
* Reporte 1: asociados agrupados por sucursal con su saldo de aportes.
*
* @param sucursales todas las sucursales
* @param asociados todos los asociados
* @return el texto del reporte
*/
    public String asociadosPorSucursal(ArrayList<Sucursal> sucursales, ArrayList<Asociado> asociados) {
        StringBuilder sb = new StringBuilder("REPORTE DE ASOCIADOS POR SUCURSAL\n\n");
        for (Sucursal s : sucursales) {
            sb.append(s).append("\n");
            double total = 0;
            for (Asociado a : asociados) {
                if (a.getSucursal().equals(s)) {
                    sb.append(" ").append(a.getCedula()).append(" ").append(a.getNombre())
                        .append(" ").append(a.getSaldoAportes()).append("\n");
                    total += a.getSaldoAportes();
                }
            }
        
        sb.append(" Total de aportes: ").append(total).append("\n\n");
        }
            return sb.toString();
}

/**
* Reporte 2: estado de los préstamos activos.
*
* @param activos préstamos activos
* @return el texto del reporte
*/
    public String prestamosActivos(ArrayList<Prestamo> activos) {
        StringBuilder sb = new StringBuilder("REPORTE DE PRÉSTAMOS ACTIVOS\n\n");
        for (Prestamo p : activos) {
            sb.append(p).append("- cuotas pendientes: ").append(p.cuotasPendientes()).append("\n");
        }
        return sb.toString();
}
/**
*
* Guarda el texto en el archivo elegido con JFileChooser.
* @param destino archivo elegido
* @param texto contenido del reporte
* @throws IOException si no se puede escribir
*/
   public void guardar(File destino, String texto) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(destino))) {
            bw.write(texto);
        }
    }
} 
