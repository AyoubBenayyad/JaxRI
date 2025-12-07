
1

Automatic Zoom
M2-GLIA- SOA -
TP 2 : XML <-> Java avec JAXB
Partie 1 - Préparation de l’environnement des TPs
1. Installation de Jakarta XML Binding : récupérer le fichier
jaxb-ri-4.0.1.ZIP de l’ENT et
décompressez le dans le répertoire
<rep-jaxb-ri>
Dans la suite,
<rep-jaxb-ri> indique le chemin du répertoire dans lequel vous avez installé jaxb-ri.
2. Ajouter les lignes suivantes dans le fichier
.bashrc
PATH=$PATH:<rep-jaxb-ri>/jaxb-ri/bin
export PATH
3. Exécuter la commande suivante pour appliquer les modification de .bashrc :
source .bashrc
4. Tester l’installation de jaxb-ri : ouvrir un shell et taper
xjc.sh
Partie 2 - Génération de classes Java à partir d’un schéma XML
Dans cette partie vous allez utiliser le compilateur
xjc.sh pour générer des classes JAVA correspondant à!
un schéma XML.
1. Récupérer le fichier source employes.xsd à partir de l’ENT
2. Explorer le fichier employes.xsd et identifier les types de données qui sont déclarés dans ce fichier.
3. Générer les classes java qui correspondent au schéma XML décrit dans le fichier employes.xsd. Les
classes java générées doivent appartenir au package
tpjaxb et elles doivent être placées dans un
répertoire nommés
tpjaxb-generated.
4. Quelles sont les classes générées ? Quel rôle est joué par chacune de ces classes ?
5. Explorez les classes java générées. Que déduisez-vous des options de lien (binding) par défaut ?
6. Redéfinir les bindings de manière à renommer la classe java générée EmployeType en
MesEmployes et la documenter avec le texte suivant « Classe générée par des mappings
personnalisés » .
7. Écrire un programme java qui utilise les classes java générée par JAXB pour créer une instance
d’employé et ensuite la sérialiser sous format XML et afficher le résultat à l’écran.
8. Modifier le programme java précédent de manière à sérialiser l’instance d’employé dans un fichier
XML (fichier
mesemployes.xml).
9. Écrire un programme java qui permet d’assembler des objets java, des instances de la classe
employés, à partir du fichier
mesemployes2.xml.
10. Récupérer le fichier source myTest.xsd à partir de l’ENT.
11. Examiner le schéma XML et répondre aux questions suivantes :
a. Quels sont les types de données définis dans ce schéma ?
b. Comment chaque type XML schéma est mapper en Java ?
c. Quelle personnalisation est définie pour l’élément « firstname » ?
d. Même question pour l’élément « lastname ».
e. Même question pour l’élément « ZipCodeType ».
12. Compiler le schéma myTest.xsd en utilisant xjc.sh. Quelles sont les classes générées ? Expliquer
l’intérêt de chacun des classes générées.
13. Ajouter la personnalisation suivante pour l’élément « ZipCodeType2" :
<xsd:annotation>
<xsd:appinfo>
<jxb:javaType name="int" />
</xsd:appinfo>
</xsd:annotation>
a. Que signifie cette annotation ?
b. Compiler le schéma myTest.xsd en utilisant xjc.sh. Quelles sont les nouvelles classes
générées ? Expliquer leur intérêt.
Partie 3 - Génération de schéma XML à partir de classes Java
Dans cette partie vous allez utiliser le compilateur
schemagen.sh pour générer un schéma XML
correspondant à une classe JAVA.
1. Récupérer le fichier source Customer.java à partir de l’ENT.
2. Importer les packages suivants :
import jakarta.xml.bind.annotation.XmlAttribute;
M2-GLIA- SOA -
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;
import java.util.*;
3. Annoter la classe Customer.java avec @XmlRootElement et générer le schéma XML correspondant.
Quel est le résultat obtenu ?
a. Que signifie l’annotation @XmlRootElement ?
b. Comment est mapper l’attribut Name ?
c. Comment est mapper l’attribut Rank ? Expliquer le choix effectué.
d. Comment est mapper l’attribut Hobbies ? Expliquer le choix effectué.
4. Ajouter l’annotation @XmlAccessorType(XmlAccessType.FIELD) et générer le schéma XML
correspondant. Quel est le résultat obtenu ?
a. Que signifie l’annotation @XmlAccessorType(XmlAccessType.FIELD) ?
b. Comment est mapper l’attribut Hobbies ? Expliquer le choix effectué.
5. Remplacer l’annotation @XmlAccessorType(XmlAccessType.FIELD) par l’annotation
@XmlAccessorType(XmlAccessType.PROPERTY) et générer le schéma XML correspondant. Quel
est le résultat obtenu ?
a. Que signifie l’annotation @XmlAccessorType(XmlAccessType.PROPERTY) ?
b. Comment est mapper l’attribut Hobbies ? Expliquer le choix effectué.
6. Ajouter l’annotation @XmlTransient au-dessus de la ligne
int id;
a. Que se passe-t-il lorsque vous générer le schéma XML ?
b. Que signifie l’annotation @XmlTransient ?
7. Remplacer l’annotation @XmlAccessorType(XmlAccessType.PROPERTY) par
@XmlAccessorType(XmlAccessType.FIELD)
a. Que se passe-t-il lorsque vous générer le schéma XML ?
8. Modifier l’annotation de la classe Customer.java de manière à :
a. changer le nom du champ Id de la classe java en un élément XML MyId dans le schéma XML.
Quel est le résultat obtenu ?
b. Transformer Name en attribut XML (au lieu d’un élément XML). Quel est le résultat obtenu ?
9. Les éléments d’un documents XML sont ordonnés. Annoter la classe Customer.java de manière à
générer les éléments XML dans l’ordre suivant : "id", "age", "name", « hobbies", « ranks ».
Partie 4 – Personnalisation des types de données : adaptateur pour le type date
1. Récupérer sur l’ENT les sources disponibles dans le répertoire
sources-partie4.
2. Donner les propriétés (et leurs types respectifs) de chacune des classes Employe.java et
Entreprise.java du package model.
3. Expliquer la signification des annotations utilisées dans chacune des 2 classes.
4. Quel est le type de la propriété
joinDate de la classe Employe.java ?
5. Comment sera traduit en XML la propriété
joinDate ?
6. Quel est le rôle de la classe TimeZoneAdaptor.java ?
7. Ecrire un programme Transfert.java qui permet d’exporter des instances des classes Employe.java
et Entreprise.java dans un document XML.
8. Tester le programme Transfert.java.
Indications
xjc.sh -p <nom-package> -d <répertoire-destination> fichier.xsd
javac -classpath .:<répertoire-jaxb-ri>/mod//jakarta.xml.bind-api.jar -d <répertoire-destination> <répertoire-
sources-java>/*.java
Execution du Marshaller
java -classpath .:/<rep-jaxb-ri>/mod/jakarta.xml.bind-api.jar:<rep-jaxb-ri>/mod/jaxb-impl.jar:<rep-jaxb-
ri>/mod/jakarta.activation.jar tpjaxb.MyMarshaller