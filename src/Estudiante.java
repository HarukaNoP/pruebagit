public class Estudiante {
    private int id;
    private String nombre;
    private String carrera;
    private Double promedio;

    public Estudiante(){}
    public Estudiante(int id, String nombre, String carrera, Double promedio){
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return "ID: " + id + "| Nombre: " + nombre + "| Carrera: " + carrera + "| Promedio: " + promedio;
    }

    //Getters
    public int getId(){return id;}
    public String getNombre(){return nombre;}
    public String getCarrera(){return carrera;}
    public Double getPromedio(){return promedio;}

    //Setters
    public void setId(int id){this.id = id;}
    public void setNombre(String nombre){this.nombre = nombre;}
    public void setCarrera(String carrera){this.carrera = carrera;}
    public void setPromedio(Double promedio){this.promedio = promedio;}
}
