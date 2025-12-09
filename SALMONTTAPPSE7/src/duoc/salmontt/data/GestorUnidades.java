package duoc.salmontt.data;

import model.UnidadOperativa;
import model.CentroCultivo;
import model.PlantaProceso;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


    public class GestorUnidades {
        private List<UnidadOperativa> unidades;

        public GestorUnidades() {
            this.unidades = new ArrayList<>();
            cargarDatos();
        }

        private void cargarDatos() {

            unidades.add(new CentroCultivo("CC-001", "Centro Isla Verde", "Región de Los Lagos", 24));
            unidades.add(new PlantaProceso("PP-001", "Planta Chiloé", "Chiloé", 12.5));
            unidades.add(new CentroCultivo("CC-002", "Centro Bahia Azul", "Región de Aysén", 18));
            unidades.add(new PlantaProceso("PP-002", "Planta Puerto Norte", "Región de Los Lagos", 8.75));
            unidades.add(new CentroCultivo("CC-003", "Centro Costa Sur", "Región de Magallanes", 30));
        }

        public List<UnidadOperativa> getUnidades() {
            return Collections.unmodifiableList(unidades);
        }


        public void mostrarTodas() {
            for (UnidadOperativa u : unidades) {
                u.mostrarInformacion();
            }
        }
    }



}
