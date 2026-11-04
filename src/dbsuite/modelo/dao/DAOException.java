package dbsuite.modelo.dao;

// Error propio para que los controladores no tengan que hablar de SQLException ya que si lo
// hicieran estarian admitiendo que detras hay una base de datos SQL
public class DAOException extends Exception {

    public DAOException(String mensaje) {
        super(mensaje);
    }

    // Guardamos el error original dentro ya que asi el mensaje bonito va por delante y el error
    // tecnico de MySQL sigue disponible para depurar
    public DAOException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
