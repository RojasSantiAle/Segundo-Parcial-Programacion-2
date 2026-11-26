/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package segundoparcial.Clases;

/**
 *
 * @author Santi
 */
public class MisionEspacial {
    protected int id_mision;
    private String nombremision;
    private String destino;
    private int presupuesto;
    private int dias;
    private AgenciaEspacial agencia_asociada;
    
    public MisionEspacial(int id_mision, String nombremision, String destino, 
            int presupuesto, int dias, AgenciaEspacial agencia_asociada){
        this.id_mision = id_mision;
        this.nombremision = nombremision;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.dias = dias;
        this.agencia_asociada = agencia_asociada;
    }
                
                
    }
    
    

