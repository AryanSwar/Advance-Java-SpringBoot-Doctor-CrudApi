package com.jsp.DoctorCrud.service;

import com.jsp.DoctorCrud.model.Doctor;

public interface DoctorService {
    Doctor saveDoctor(Doctor doctor);

    Doctor findDoctor(int id);

    Doctor updateDoctor(Doctor doctor);

    void deleteDoctor(int id);
}
