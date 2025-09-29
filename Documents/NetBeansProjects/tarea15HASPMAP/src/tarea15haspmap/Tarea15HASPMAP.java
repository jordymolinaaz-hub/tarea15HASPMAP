/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea15haspmap;

import java.util.HashMap;

/**
 *
 * @author Jordy Molina
 */
public class Tarea15HASPMAP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Maria Garcia");
        informacionPersonal.put("edad", 28);
        informacionPersonal.put("ciudad", "Guayaquil");
        
        System.out.println("Inicial: " + informacionPersonal);
        
        
        informacionPersonal.put("ciudad", "Ibarra");
        informacionPersonal.put("profesion", "Medicina");
        
        
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.put("telefono", "0999123456");
        }
        
        informacionPersonal.remove("edad");
        
        System.out.println("Final: " + informacionPersonal);
    }
}
    

