package edu.jpa;

import edu.jpa.entity.Company;
import edu.jpa.service.CompanyService;
import org.apache.log4j.PropertyConfigurator;


public class Launcher {
    public static void main(String[] args) {
        PropertyConfigurator.configure(Launcher.class.getResource("/log4j.properties"));

        CompanyService service = new CompanyService();
        // Initialize DB with a single company "Microsoft"
        service.init();
        Company company = service.getCompany(1);

        company.setName("International Business Machines (IBM)");
        service.saveCompany(company);
    }
}
