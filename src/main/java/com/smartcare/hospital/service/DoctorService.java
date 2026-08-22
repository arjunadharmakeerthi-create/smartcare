package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Doctor;
import com.smartcare.hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.math.BigDecimal;
@Service
public class DoctorService{

    @Autowired
    private DoctorRepository repository;

    public List<Doctor> getAll(){return repository.findAll();}

    public Doctor getById(int id){
        return repository.findById(id).orElse( null);
    }

    private void validateDoctor(Doctor doctor){
        if (doctor.getName() == null || doctor.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name cannot be empty");
        }

        if(doctor.getSpciali()==null || doctor.getSpciali().trim().isEmpty()){
            throw new IllegalArgumentException("Doctor's Specialization cannot be empty");
        }

        if(doctor.getQualifi() == null || doctor.getQualifi().trim().isEmpty()){
            throw new IllegalArgumentException("Doctor's Qualification cannot be empty");
        }

        if (doctor.getContactNumber() == null || doctor.getContactNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor contact number cannot be empty");
        }

        if(doctor.getConsfee() == null || doctor.getConsfee().compareTo(BigDecimal.ZERO) <= 0){
           throw new IllegalArgumentException("Consultation fee must be greater than zero");
        }


    }

    public Doctor create(Doctor doc){
        validateDoctor(doc);
        return repository.save(doc);
    }

    public Doctor update(int id, Doctor updatedItem){
        Doctor exitingDoctor = repository.findById(id).orElse(null);

        if(exitingDoctor == null){
            throw new IllegalArgumentException("Doctor with that ID, Not Found" +id);
        }
        exitingDoctor.setName(updatedItem.getName());
        exitingDoctor.setContactNumber(updatedItem.getContactNumber());
        exitingDoctor.setSpciali(updatedItem.getSpciali());
        exitingDoctor.setQualifi(updatedItem.getQualifi());
        exitingDoctor.setDepid(updatedItem.getDepid());
        exitingDoctor.setConsfee(updatedItem.getConsfee());

        validateDoctor(exitingDoctor);
        return repository.save(exitingDoctor);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
