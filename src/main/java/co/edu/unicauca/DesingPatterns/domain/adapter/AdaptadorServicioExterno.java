/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.adapter;

import org.json.JSONObject;

public class AdaptadorServicioExterno implements CompanyDataProvider {
    private ExternalService servicioExterno;

    public AdaptadorServicioExterno() {
        this.servicioExterno = new ExternalService();
    }

    @Override
    public Company getCompany() {
        System.out.println("Obteniendo datos de la compañia...");
        String jsonData = servicioExterno.getCompanyData();
        JSONObject json = new JSONObject(jsonData);
        Company empresa = new Company();
        empresa.setNombre(json.getString("name"));
        return empresa;
    }
}