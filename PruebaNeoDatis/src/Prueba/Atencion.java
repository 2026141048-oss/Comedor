package Prueba;
/*
 * Representa el registro del comedor 
 * Posee un encapsulamiento respecto a el almacenamiento de los datos 
 * 
 * @author Marvin Paucar Castro
 */
public class Atencion {

    // Atributos privados que almacenan los datos de la atención (Encapsulamiento)
    private String codigo;
    private String estudiante;
    private String turno; // Valores esperados: Desayuno, Almuerzo o Cena

    /**
     * Constructor vacío.
     * Permite crear un objeto Atencion sin datos iniciales para llenarlo después mediante setters.
     */
    public Atencion() {
    }

    /**
     * Constructor con parámetros.
     * Inicializa una nueva atención asignando todos sus valores desde el momento en que se crea.
     *
     * @param codigo     Identificador único de la atención o del estudiante.
     * @param estudiante Nombre completo del estudiante atendido.
     * @param turno      Horario o tipo de comida (Desayuno, Almuerzo o Cena).
     */
    public Atencion(String codigo, String estudiante, String turno) {
        this.codigo = codigo;
        this.estudiante = estudiante;
        this.turno = turno;
    }

    // --- MÉTODOS DE ACCESO (GETTERS Y SETTERS) ---
    // Permiten leer y modificar los atributos privados de forma controlada.

    /**
     * Obtiene el código de la atención.
     * @return El código actual.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Actualiza o asigna un nuevo código a la atención.
     * @param codigo El nuevo código a guardar.
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el nombre del estudiante.
     * @return El nombre del estudiante.
     */
    public String getEstudiante() {
        return estudiante;
    }

    /**
     * Actualiza o asigna el nombre del estudiante.
     * @param estudiante El nuevo nombre a guardar.
     */
    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    /**
     * Obtiene el turno de la atención.
     * @return El turno registrado.
     */
    public String getTurno() {
        return turno;
    }

    /**
     * Actualiza o asigna el turno de la atención.
     * @param turno El nuevo turno (Desayuno, Almuerzo o Cena).
     */
    public void setTurno(String turno) {
        this.turno = turno;
    }

    /**
     * Genera una representación en texto del objeto con todos sus datos.
     * Se ejecuta automáticamente al imprimir el objeto en consola con System.out.println().
     *
     * @return Cadena de texto con los valores de los atributos.
     */
    @Override
    public String toString() {
        return "Atencion{" +
                "codigo='" + codigo + '\'' +
                ", estudiante='" + estudiante + '\'' +
                ", turno='" + turno + '\'' +
                '}';
    }
}