package com.jsp.DoctorCrud.service.impl;

import com.jsp.DoctorCrud.model.Doctor;
import com.jsp.DoctorCrud.repository.DoctorRepository;
import com.jsp.DoctorCrud.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    DoctorRepository doctorRepository;

    @Override
    public Doctor saveDoctor(Doctor doctor)
    {
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor findDoctor(int id)
    {
        return doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
    }

    @Override
    public Doctor updateDoctor(Doctor doctor)
    {
        Doctor  doctor1 = doctorRepository.findById(doctor.getId()).orElseThrow(()->new RuntimeException("Doctor not found"));
        return doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(int id)
    {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
        doctorRepository.delete(doctor);

    }
}
