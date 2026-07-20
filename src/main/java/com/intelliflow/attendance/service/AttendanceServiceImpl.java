package com.intelliflow.attendance.service;


import com.intelliflow.attendance.dto.AttendanceDTO;
import com.intelliflow.attendance.entity.Attendance;
import com.intelliflow.attendance.repository.AttendanceRepository;
import com.intelliflow.employee.entity.Employee;
import com.intelliflow.employee.repository.EmployeeRepository;
import com.intelliflow.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl
        implements AttendanceService {


    private final AttendanceRepository repository;

    private final EmployeeRepository employeeRepository;



    @Override
    public Attendance createAttendance(AttendanceDTO dto) {


        Employee employee =
                employeeRepository.findById(dto.getEmployeeId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found"));



        Attendance attendance = Attendance.builder()

                .attendanceDate(dto.getAttendanceDate())
                .status(dto.getStatus())
                .checkInTime(dto.getCheckInTime())
                .checkOutTime(dto.getCheckOutTime())
                .employee(employee)

                .build();



        return repository.save(attendance);

    }



    @Override
    public List<Attendance> getAllAttendance() {

        return repository.findAll();

    }



    @Override
    public Attendance getAttendanceById(Long id) {


        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Attendance not found"));
    }



    @Override
    public Attendance updateAttendance(Long id,
                                       AttendanceDTO dto) {


        Attendance attendance =
                getAttendanceById(id);



        attendance.setAttendanceDate(
                dto.getAttendanceDate());


        attendance.setStatus(
                dto.getStatus());


        attendance.setCheckInTime(
                dto.getCheckInTime());


        attendance.setCheckOutTime(
                dto.getCheckOutTime());



        if(dto.getEmployeeId()!=null){

            Employee employee =
                    employeeRepository.findById(
                                    dto.getEmployeeId())

                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Employee not found"));


            attendance.setEmployee(employee);

        }


        return repository.save(attendance);

    }




    @Override
    public void deleteAttendance(Long id) {


        Attendance attendance =
                getAttendanceById(id);


        repository.delete(attendance);

    }

}