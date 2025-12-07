# Rapport TP2 - JAXB

**Nom :** Benayyad  
**Prénom :** Ayoub  

---

## Partie 1 - Préparation de l’environnement

L'installation de Jakarta XML Binding (JAXB) a été réalisée. 
La commande `xjc -version` a été exécutée pour valider l'installation.


![alt text](image.png)
---

## Partie 2 - Génération de classes Java à partir d’un schéma XML

### 1-5. Analyse et Génération
Le fichier `sources/employes.xsd` a été analysé. La commande suivante a été utilisée pour générer les classes :
```bash
xjc -p tpjaxb -d tpjaxb-generated sources/employes.xsd
```

### 6. Personnalisation des bindings
Pour renommer la classe `EmployeType` en `MesEmployes`, j'ai modifié le fichier `sources/employes.xsd` en ajoutant les annotations JAXB suivantes :

**Extrait de `employes.xsd` :**
```xml
<xsd:complexType name="employeType">
    <xsd:annotation>
      <xsd:appinfo>
        <jxb:class name="MesEmployes">
          <jxb:javadoc>Classe générée par des mappings personnalisés</jxb:javadoc>
        </jxb:class>
      </xsd:appinfo>
    </xsd:annotation>
    <!-- ... suite du schéma ... -->
</xsd:complexType>
```

### 7-9. Sérialisation et Désérialisation (Programme Java)
Un programme `Main.java` a été implémenté pour tester la création, la sérialisation (écriture XML) et la désérialisation (lecture XML).

**Code source : `src/Main.java`**
```java
package tpexo2; // (ou default package selon compilation)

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
            // Création de l'objet
            ObjectFactory factory = new ObjectFactory();
            MesEmployes employe = factory.createMesEmployes();
            employe.setNom("Dupont");
            employe.setPrenom("Jean");
            employe.setNss("1234567890123");
            
            // ... (setup adresse) ...

            // Sérialisation
            JAXBContext context = JAXBContext.newInstance("tpjaxb");
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            
            System.out.println("Resultat XML :");
            JAXBElement<MesEmployes> element = factory.createEmploye(employe);
            marshaller.marshal(element, System.out);
            marshaller.marshal(element, new File("mesemployes.xml"));

            // Désérialisation de mesemployes2.xml
            Unmarshaller unmarshaller = context.createUnmarshaller();
            JAXBElement<MesEmployes> root = unmarshaller.unmarshal(new StreamSource(new File("mesemployes2.xml")), MesEmployes.class);
            System.out.println("Employe lu par type: " + root.getValue().getNom());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

![alt text](image-1.png)

### 11-13. Analyse `myTest.xsd` et Personnalisation
Pour forcer le type `int` sur `ZipCodeType2`, j'ai ajouté l'annotation `<jxb:javaType>` :

**Extrait de `myTest.xsd` modifié :**
```xml
<xsd:simpleType name="ZipCodeType2">
   <xsd:annotation>
      <xsd:appinfo>
         <jxb:javaType name="int" />
      </xsd:appinfo>
   </xsd:annotation>
   <xsd:restriction base="xsd:integer">
    <!-- ... -->
  </xsd:restriction>
</xsd:simpleType>
```
Cela a permis de générer le champ `zip2` en tant que `int` (primitif) dans la classe `Fullpersoninfo.java`.

---

## Partie 3 - Génération de schéma XML à partir de classes Java

J'ai annoté la classe `Customer.java` pour contrôler la génération du schéma. Voici la classe finale utilisée pour générer le schéma ordonné :

**Code source : `src/test/Customer.java`**
```java
package test;

import javax.xml.bind.annotation.*;
import java.util.*;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder={"id", "age", "name", "hobbies", "rank"})
public class Customer {

    String name;
    int age;
    
    @XmlElement(name="MyId")
    int id;
    
    private int rank;
    
    // Le champ hobbies est pris en compte grâce à XmlAccessorType.FIELD
    private List<String> hobbies;

    // Getters et Setters...
}
```

**Schéma généré (`schema1.xsd`) :**
```xml
<xs:complexType name="customer">
    <xs:sequence>
      <xs:element name="MyId" type="xs:int"/>
      <xs:element name="age" type="xs:int"/>
      <xs:element name="name" type="xs:string" minOccurs="0"/>
      <xs:element name="hobbies" type="xs:string" nillable="true" minOccurs="0" maxOccurs="unbounded"/>
      <xs:element name="rank" type="xs:int"/>
    </xs:sequence>
</xs:complexType>
```

---

## Partie 4 – Personnalisation des types de données : adaptateur pour le type date

### Analyse du modèle
La classe `Employe` utilise un adaptateur pour gérer le type `ZonedDateTime`.

**Extrait de `Employe.java` :**
```java
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Employe {
  // ...
  @XmlJavaTypeAdapter(TimeZoneAdaptor.class)
  ZonedDateTime joinDate;
  // ...
}
```

Si l'on n'utilise pas d'adaptateur, JAXB ne sait pas comment sérialiser `ZonedDateTime` par défaut ou pourrait le faire de manière incorrecte. L'adaptateur permet de définir manuellement la conversion String <-> Objet.

**Code de l'adaptateur : `src/tpexo3/adapter/TimeZoneAdaptor.java`**
```java
public class TimeZoneAdaptor extends XmlAdapter<String, ZonedDateTime> {
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    @Override
    public ZonedDateTime unmarshal(String v) throws Exception {
        return ZonedDateTime.parse(v, dateTimeFormatter);
    }

    @Override
    public String marshal(ZonedDateTime v) throws Exception {
       return dateTimeFormatter.format(v);
    }
}
```

### Programme de Transfert
J'ai écrit le programme `Transfert.java` pour générer un fichier XML contenant une entreprise et des employés.

**Code source : `src/tpexo3/Transfert.java`**
```java
package tpexo3;

import tpexo3.model.Employe;
import tpexo3.model.Entreprise;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.util.ArrayList;
import java.time.ZonedDateTime;

public class Transfert {
    public static void main(String[] args) {
        try {
            Entreprise entreprise = new Entreprise();
            entreprise.setName("Tech Corp");
            
            Employe emp1 = new Employe();
            emp1.setName("Alice");
            emp1.setJoinDate(ZonedDateTime.now());
            // ... (setup autres employés) ...
            
            ArrayList<Employe> list = new ArrayList<>();
            list.add(emp1);
            entreprise.setList(list);
            
            JAXBContext context = JAXBContext.newInstance(Entreprise.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            
            marshaller.marshal(entreprise, System.out);
        } catch (Exception e) { e.printStackTrace(); }
    }
}
```

![alt text](image-2.png)
