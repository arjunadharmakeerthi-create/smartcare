package com.smartcare.hospital.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Doctor")
@AttributeOverrides({
        @AttributeOverride(name = "name", column = @Column(name = "DocName")),
        @AttributeOverride(name = "contactNumber", column = @Column(name = "ContactNumber"))
})
public class Doctor extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DoctorID")
    private int doctorid;

    public int getDoctorid() {
        return doctorid;
    }

    public void setDoctorid(int doctorid) {
        this.doctorid = doctorid;
    }
    
    @Column(name = "Specialization")
    private String spciali;

    public String getSpciali(){
        return spciali;
    }

    public void setSpciali(String spciali){
        this.spciali = spciali;
    }

    @Column(name = "Qualification")
    private String qualifi;

    public String getQualifi(){
        return qualifi;
    }

    public void setQualifi(String qualifi){
        this.qualifi = qualifi;
    }

    @Column(name = "DepID")
    private int depid;

    public int getDepid(){
        return depid;
    }

    public void setDepid(int depid){
        this.depid = depid;
    }

    @Column(name="ConsultationFee")
    private BigDecimal consfee;

    public BigDecimal getConsfee(){
        return consfee;
    }

    public void setConsfee(BigDecimal consfee){
        this.consfee = consfee;
    }
}
