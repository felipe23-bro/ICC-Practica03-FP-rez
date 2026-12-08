public class Mensaje {
   private String contenido;
   private boolean escuchado;

   public Mensaje(String contenido) {
      this.contenido = contenido;
      this.escuchado = false;
   }

   public Mensaje() {
      this.contenido = "";
      this.escuchado = false;
   }

   public Mensaje(String contenido, boolean escuchado) {
      this.contenido = contenido;
      this.escuchado = escuchado;
   }

   public String getContenido() {
      return this.contenido;
   }

   public boolean getEscuchado() {
      return this.escuchado;
   }

   public void setContenido(String contenido) {
      this.contenido = contenido;
   }

   public void setEscuchado(boolean escuchado) {
      this.escuchado = escuchado;
   }

   public String escuchar() {
      this.escuchado = true;
      return this.contenido;
   }

   public boolean fueEscuchado() {
      return this.escuchado;
   }
}

     


     







