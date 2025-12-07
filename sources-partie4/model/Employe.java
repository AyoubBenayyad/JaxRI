package tpexo3.model;

 import tpexo3.adapter.TimeZoneAdaptor;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
//import org.eclipse.persistence.oxm.annotations.XmlCDATA;


import java.time.ZonedDateTime;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Employe {

  @XmlAttribute
  int id;

  String name;

  String Salary;

 // @XmlCDATA
  String bio;

  @XmlJavaTypeAdapter(TimeZoneAdaptor.class)
  ZonedDateTime joinDate;

  //getters, setters
    public int getId() {
return id;
}

public void setId(int id) {
this.id = id;
}
  public String getName() {
return name;
}

public void setName(String name) {
this.name = name;
}
  
    public String getSalary() {
return name;
}

public void setSalary(String name) {
this.name = name;
}
    public String getBio() {
return name;
}

public void setBio(String name) {
this.name = name;
}

public ZonedDateTime  getjoinDate() {
return joinDate;
}

public void setJoinDate(ZonedDateTime z) {
this.joinDate = z;
}
}

