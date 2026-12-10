/**
 * Describe los métodos de la clase Corbata
 * author: Marina
 * version: 1.0
 */
public class Corbata{
    //Atributos de la clase
    private String nombreMarca;
    private int numeroPaisesExportada;
    private boolean exitosa;
    
    /**
     * Constructor de la clase Corbata
     * @param laMarca indica la marca de la corbata
     * @param paises indica el número de países a los que se exporta
     * @param esExitosa indica si la corbata tiene éxito
     */
    public Corbata (String laMarca, int numeroPaises, boolean esExitosa){
        nombreMarca = laMarca;
        numeroPaisesExportada = numeroPaises;
        exitosa = esExitosa;
    }
    
    /**
     * Método que devuelve el nombre de la marca
     * @return el nombre de la marca
     */
    public String getMarca(){
        return nombreMarca;
    }
    
    /**
     * Método que devuelve el número de países a los que se exporta
     * @return numeroPaisesExportada el número de países a los que se exporta
     */
    public int getPaisesExportada(){
        return numeroPaisesExportada;
    }
    
    /**
     * Método que nos hace saber si la corbata es exitosa
     * @return exitosa afirmación o negación del éxito
     */
    public boolean isExitosa(){
        return exitosa;
    }
    
    /**
     * Método que permite escribir el nombre de la marca
     * @param marca el nombre de la marca
     */
    public void setMarca(String marca){
        nombreMarca = marca;
    }
    
    /**
     * Método que permite añadir el número de países a los que se exporta
     * @param paises número de países
     */
    public void setNumeroPaisesExportada(int paises){
        numeroPaisesExportada = paises;
    }
    
    /**
     * Método que permite señalar si tiene éxito
     * @param tieneExito si tiene o no éxito
     */
    public void setExitosa(boolean tieneExito){
        exitosa = tieneExito;
    }
    
    /**
     * Método que imprime los detalles de la corbata por pantalla
     */
    public void imprimirDetalles(){
        String detalles = "Marca: " + nombreMarca + " | " + "Número de países: " + numeroPaisesExportada + " | " + "¿Exitosa? : ";
        if (exitosa == false){
            detalles = detalles + "No";
            System.out.println(detalles);
        }else{
            detalles = detalles + "Sí";
            System.out.println(detalles);
        }
    }
    
    /**
     * Método que devuelve los detalles de la corbata
     */
    public String getDetalles(){
        String detalles = "Marca: " + nombreMarca + " | " + "Número de países: " + numeroPaisesExportada + " | " + "¿Exitosa? : "; 
        if (exitosa == false){
            detalles = detalles + "No";
        }else{
            detalles = detalles + "Sí";
        }
        return detalles;
    }
}