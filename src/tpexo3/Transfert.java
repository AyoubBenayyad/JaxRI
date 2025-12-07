package tpexo3;

import tpexo3.model.Employe;
import tpexo3.model.Entreprise;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class Transfert {
    public static void main(String[] args) {
        try {
            // Create Entreprise
            Entreprise entreprise = new Entreprise();
            entreprise.setName("Tech Corp");

            // Create Employes
            Employe emp1 = new Employe();
            emp1.setId(1);
            emp1.setName("Alice");
            emp1.setSalary("50000");
            emp1.setBio("Developer");
            emp1.setJoinDate(ZonedDateTime.now());

            Employe emp2 = new Employe();
            emp2.setId(2);
            emp2.setName("Bob");
            emp2.setSalary("60000");
            emp2.setBio("Manager");
            emp2.setJoinDate(ZonedDateTime.now().minusYears(1));

            List<Employe> list = new ArrayList<>();
            list.add(emp1);
            list.add(emp2);

            entreprise.setList(list);

            // Marshall
            JAXBContext context = JAXBContext.newInstance(Entreprise.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            System.out.println("Resultat XML :");
            marshaller.marshal(entreprise, System.out);

            marshaller.marshal(entreprise, new File("entreprise.xml"));
            System.out.println("\nFichier entreprise.xml genere.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
