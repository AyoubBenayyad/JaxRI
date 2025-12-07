import tpjaxb.MesEmployes;
import tpjaxb.AdresseType;
import tpjaxb.ObjectFactory;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.JAXBElement;
import javax.xml.transform.stream.StreamSource;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- Question 7 & 8: Creation et Serialisation ---");
            // Factory
            ObjectFactory factory = new ObjectFactory();

            // Create Objects
            MesEmployes employe = factory.createMesEmployes();
            employe.setNom("Dupont");
            employe.setPrenom("Jean");
            employe.setNss("1234567890123");

            AdresseType adresse = factory.createAdresseType();
            adresse.setRue("Rue de la Paix");
            adresse.setVille("Paris");
            adresse.setCodeP(75000);
            adresse.setNum(10);

            employe.setAdresse(adresse);

            // Wrap in JAXBElement
            JAXBElement<MesEmployes> element = factory.createEmploye(employe);

            // JAXB Context
            JAXBContext context = JAXBContext.newInstance("tpjaxb");
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            // Q7: Display on screen
            System.out.println("Resultat XML :");
            marshaller.marshal(element, System.out);

            // Q8: Save to file
            File file = new File("mesemployes.xml");
            marshaller.marshal(element, file);
            System.out.println("\n\nFichier mesemployes.xml genere.");

            System.out.println("\n--- Question 9: Deserialisation ---");
            // Q9: Unmarshal mesemployes2.xml
            File file2 = new File("mesemployes2.xml");
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // Note: mesemployes2.xml uses root element <employeType>, not <employe>.
            // We need to handle this. If it matches the type but not the element name
            // expected by JAXBContext (if mapped to @XmlRegistry),
            // we might need to unmarshal by type.

            // Trying generic unmarshal first
            try {
                Object result = unmarshaller.unmarshal(file2);
                if (result instanceof JAXBElement) {
                    MesEmployes e2 = ((JAXBElement<MesEmployes>) result).getValue();
                    System.out.println("Employe lu (JAXBElement): " + e2.getNom() + " " + e2.getPrenom());
                } else {
                    // Could be MesEmployes directly if @XmlRootElement was present (it's not)
                    System.out.println("Objet lu: " + result.getClass().getName());
                }
            } catch (Exception e) {
                System.out.println("Standard unmarshal failed (expected), trying partial/type unmarshal...");
                // Fallback: Unmarshal by declared type
                JAXBElement<MesEmployes> root = unmarshaller.unmarshal(new StreamSource(file2), MesEmployes.class);
                MesEmployes e2 = root.getValue();
                System.out.println("Employe lu par type: " + e2.getNom() + " " + e2.getPrenom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
