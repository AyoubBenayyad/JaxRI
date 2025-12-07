package tpexo3.model;

import javax.xml.bind.annotation.*;

import java.util.List;

@XmlRootElement
@XmlType(propOrder = { "name", "list" })
@XmlAccessorType(XmlAccessType.FIELD)
public class Entreprise {

    @XmlElement(name = "employes")
    List<Employe> list;

    String name;

    // getters, and setters

    public void setList(List<Employe> l) {
        this.list = l;
    }

    public List<Employe> getList() {
        return list;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
