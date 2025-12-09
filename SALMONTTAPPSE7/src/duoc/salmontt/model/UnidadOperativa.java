package duoc.salmontt.model;

     public abstract class UnidadOperativa {
        private String id;
        private String nombre;
        private String ubicacion;

        public UnidadOperativa(String id, String nombre, String ubicacion) {
            this.id = id;
            this.nombre = nombre;
            this.ubicacion = ubicacion;
        }

        public String getId() { return id; }
        public String getNombre() { return nombre; }
        public String getUbicacion() { return ubicacion; }

        /**
         * Método polimórfico: cada subclase debe sobrescribirlo.
         */
        public abstract void mostrarInformacion();
    }



}
