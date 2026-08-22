
package com.smartcare.hospital.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

@MappedSuperclass
public abstract class Person { //abstract means that this class can never be directly create as an object



private String name;

private String contactNumber;

public String getName(){
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getContactNumber(){
    return contactNumber;
}

public void setContactNumber(String contactNumber){
    this.contactNumber = contactNumber;
}
}

