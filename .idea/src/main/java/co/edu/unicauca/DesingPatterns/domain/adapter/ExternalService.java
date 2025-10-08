/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.adapter;

/**
 *
 * @author crist
 */
public class ExternalService {

    public String getCompanyData() {
        System.out.println("llamado al servicio externo...");
        return "{\"name\":\"Empaques del Cauca\"}";
    }
}
