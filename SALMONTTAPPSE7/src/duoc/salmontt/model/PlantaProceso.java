package duoc.salmontt.model;

 public class PlantaProceso extends UnidadOperativa {
        private double capacidadToneladas; // capacidad de procesamiento por día

        public PlantaProceso(String id, String nombre, String ubicacion, double capacidadToneladas) {
            super(id, nombre, ubicacion);
            this.capacidadToneladas = capacidadToneladas;
        }

        public double getCapacidadToneladas() { return capacidadToneladas; }

        @Override
        public void mostrarInformacion() {
            System.out.println("--- Planta de Proceso ---");
            System.out.println("ID: " + getId());
            System.out.println("Nombre: " + getNombre());
            System.out.println("Ubicación: " + getUbicacion());
            System.out.println("Capacidad (t/día): " + capacidadToneladas);
            System.out.println();
        }
    }


