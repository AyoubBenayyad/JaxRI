package tpexo3.model;

import tpexo3.adapter.TimeZoneAdaptor;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.time.ZonedDateTime;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Employe {

    @XmlAttribute
    int id;

    String name;

    String Salary;

    String bio;

    @XmlJavaTypeAdapter(TimeZoneAdaptor.class)
    ZonedDateTime joinDate;

    // getters, setters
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
        return Salary;
    }

    public void setSalary(String s) {
        this.Salary = s;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public ZonedDateTime getjoinDate() {
        return joinDate;
    }

    public void setJoinDate(ZonedDateTime z) {
        this.joinDate = z;
    }
}
