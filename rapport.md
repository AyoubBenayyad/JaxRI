# Rapport TP2 - JAXB

**Nom :** Benayyad  
**Prénom :** Ayoub  

---

## Partie 1 - Préparation de l’environnement

J'ai installé Jakarta XML Binding (JAXB) et configuré le PATH.
Voici le résultat de la commande `xjc -version` :

![alt text](image.png)

---

## Partie 2 - Génération de classes Java à partir d’un schéma XML

### Questions 1 à 5
J'ai analysé le fichier `sources/employes.xsd`.
Pour générer les classes, j'ai lancé la commande :
```bash
xjc -p tpjaxb -d tpjaxb-generated sources/employes.xsd
```

**Classes générées :**
*   **`EmployeType.java`** : Classe représentant un employé (nss, nom, prenom, adresse).
*   **`AdresseType.java`** : Classe représentant l'adresse.
*   **`ObjectFactory.java`** : Fabrique pour créer les instances.

**Bindings :**
Par défaut, JAXB transforme les types complexes du XSD en classes Java et les types simples en types Java (String, int). Les noms reprennent ceux du schéma.

### Question 6 (Personnalisation)
Pour renommer `EmployeType` en `MesEmployes`, j'ai ajouté ceci dans le fichier XSD :
```xml
<xsd:annotation>
  <xsd:appinfo>
    <jxb:class name="MesEmployes">
      <jxb:javadoc>Classe générée par des mappings personnalisés</jxb:javadoc>
    </jxb:class>
  </xsd:appinfo>
</xsd:annotation>
```

### Questions 7 à 9 (Programme Java)
J'ai écrit le programme `Main.java` pour tester la création, la sérialisation (XML) et la désérialisation.

**Code `src/Main.java` :**
```java
package tpexo2;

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
            // Création instances... (voir code source complet)
            ObjectFactory factory = new ObjectFactory();
            MesEmployes employe = factory.createMesEmployes();
            employe.setNom("Dupont");
            // ...

            JAXBContext context = JAXBContext.newInstance("tpjaxb");
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            
            System.out.println("Resultat XML :");
            JAXBElement<MesEmployes> element = factory.createEmploye(employe);
            marshaller.marshal(element, System.out);
            
            // Désérialisation mesemployes2.xml
            Unmarshaller unmarshaller = context.createUnmarshaller();
            JAXBElement<MesEmployes> root = unmarshaller.unmarshal(new StreamSource(new File("mesemployes2.xml")), MesEmployes.class);
            System.out.println("Employe lu par type: " + root.getValue().getNom());
        } catch (Exception e) { e.printStackTrace(); }
    }
}
```

Voici l'exécution :

![alt text](image-1.png)

### Question 11 (Analyse myTest.xsd)
*   **Types :** `ZipCodeType` (int custom), `ZipCodeType2` (int restreint), `personinfo`, `fullpersoninfo`.
*   **Mapping :** `personinfo` devient `Personinfo`, `fullpersoninfo` hérite de `Personinfo`.
*   **Personnalisations :** 
    *   `firstname` -> `myfirstname` (avec méthode isSet).
    *   `lastname` -> `mylastname` (sans méthode isSet).
    *   `ZipCodeType` -> forcé en `int` via `MyDatatypeConverter`.

### Questions 12 et 13
Pour que `ZipCodeType2` soit généré en `int` au lieu de `BigInteger`, j'ai ajouté l'annotation :
```xml
<jxb:javaType name="int" />
```
Le résultat dans `Fullpersoninfo.java` montre bien un champ de type `int`.

---

## Partie 3 - Génération de schéma XML à partir de classes Java

J'ai travaillé sur la classe `Customer.java` étape par étape.

1.  **Question 3 :** Avec `@XmlRootElement`, le champ `hobbies` (privé) n'était pas dans le schéma.
2.  **Question 4 :** Avec `@XmlAccessorType(XmlAccessType.FIELD)`, tous les champs apparaissent, y compris `hobbies`.
3.  **Question 5 :** Avec `PROPERTY`, `hobbies` disparaît car il n'a pas de getter/setter.
4.  **Questions 6-7 :** L'annotation `@XmlTransient` sur le champ `id` ne fonctionne qu'en mode `FIELD`. En mode `PROPERTY`, elle est ignorée sur le champ.
5.  **Question 8 :** J'ai utilisé `@XmlElement(name="MyId")` pour renommer `id` et `@XmlAttribute` pour passer `name` en attribut.
6.  **Question 9 :** Pour ordonner les éléments avec `@XmlType(propOrder=...)`, j'ai dû enlever l'annotation `@XmlAttribute` de `name` car on ne peut pas ordonner un attribut dans une séquence d'éléments.

**Code final `Customer.java` :**
```java
package test;

import javax.xml.bind.annotation.*;
import java.util.*;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder={"id", "age", "name", "hobbies", "rank"})
public class Customer {
    
    String name; // Repassé en élément pour le propOrder
    int age;
    
    @XmlElement(name="MyId")
    int id;
    
    private int rank;
    private List<String> hobbies;
    // ...
}
```

---

## Partie 4 – Personnalisation des types de données : adaptateur pour le type date

### Analyse (Questions 2 à 6)
**Classe Employe :**
*   Propriétés : `id` (int, attribut), `name`, `Salary`, `bio`, `joinDate`.
*   Annotation `@XmlJavaTypeAdapter(TimeZoneAdaptor.class)` sur `joinDate`.

**Classe Entreprise :**
*   Propriétés : `name`, `list` (renommée en `employes`).

**Gestion de la date :**
La propriété `joinDate` est un `ZonedDateTime`. JAXB ne sait pas le convertir tout seul.
L'adaptateur `TimeZoneAdaptor` sert à le transformer en `String` (format ISO-8601) pour le XML et inversement.

**Code de l'adaptateur :**
```java
public class TimeZoneAdaptor extends XmlAdapter<String, ZonedDateTime> {
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
    public ZonedDateTime unmarshal(String v) { return ZonedDateTime.parse(v, dateTimeFormatter); }
    public String marshal(ZonedDateTime v) { return dateTimeFormatter.format(v); }
}
```

### Programme Transfert (Questions 7-8)
J'ai écrit le programme pour générer le fichier XML final.

**Code `src/tpexo3/Transfert.java` :**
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
            // ...
            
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

**Résultat :**

![alt text](image-2.png)
