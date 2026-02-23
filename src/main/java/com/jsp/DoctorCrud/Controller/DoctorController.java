package com.jsp.DoctorCrud.Controller;

import com.jsp.DoctorCrud.model.Doctor;
import com.jsp.DoctorCrud.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class DoctorController
{

    @Autowired
    DoctorService service;

    @PostMapping("/doctor/save")
    public Doctor save(@RequestBody Doctor doctor)
    {
        return service.saveDoctor(doctor);
    }

    @GetMapping("/doctor/find")
    public Doctor findById(@RequestParam int id)
    {
        return service.findDoctor(id);
    }

    @PutMapping("/doctor/update")
    public Doctor updateDoctor(@RequestBody Doctor doctor)
    {
        return service.updateDoctor(doctor);
    }

    @DeleteMapping("/doctor/delete")
    public String deleteDoctor(int id)
    {
        service.deleteDoctor(id);
        return "Doctor deleted successfully";
    }
}
