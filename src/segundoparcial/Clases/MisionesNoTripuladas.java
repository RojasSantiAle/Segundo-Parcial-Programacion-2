/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package segundoparcial.Clases;
import segundoparcial.Enumerados.Dispositivos;

/**
 *
 * @author Santi
 */
public class MisionesNoTripuladas extends MisionEspacial{
    private Dispositivos dispositivo;
     public MisionesNoTripuladas(Dispositivos dispostivo, int id_mision,
            String nombremision, String destino,int presupuesto,int dias, 
            AgenciaEspacial agencia_asociada){
        super(id_mision, nombremision, destino, presupuesto, dias, agencia_asociada);
        this.dispositivo = dispositivo;
    }
    
    
}
