/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package segundoparcial.Clases;

/**
 *
 * @author Santi
 */
public class MisionesTripuladas extends MisionEspacial{
    private int cant_tripulantes;
    public MisionesTripuladas(int cant_tripulantes, int id_mision,
            String nombremision, String destino,int presupuesto,int dias, 
            AgenciaEspacial agencia_asociada){
        super(id_mision, nombremision, destino, presupuesto, dias, agencia_asociada);
        this.cant_tripulantes = cant_tripulantes;
    }
    
}
