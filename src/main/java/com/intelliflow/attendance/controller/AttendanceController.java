package com.intelliflow.attendance.controller;


import com.intelliflow.attendance.dto.AttendanceDTO;
import com.intelliflow.attendance.entity.Attendance;
import com.intelliflow.attendance.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {


    private final AttendanceService service;



    @PostMapping
    public Attendance createAttendance(
            @Valid @RequestBody AttendanceDTO dto){

        return service.createAttendance(dto);
    }



    @GetMapping
    public List<Attendance> getAllAttendance(){

        return service.getAllAttendance();
    }



    @GetMapping("/{id}")
    public Attendance getAttendanceById(
            @PathVariable Long id){

        return service.getAttendanceById(id);
    }



    @PutMapping("/{id}")
    public Attendance updateAttendance(
            @PathVariable Long id,
            @Valid @RequestBody AttendanceDTO dto){

        return service.updateAttendance(id,dto);
    }



    @DeleteMapping("/{id}")
    public String deleteAttendance(
            @PathVariable Long id){

        service.deleteAttendance(id);

        return "Attendance deleted successfully";
    }

}