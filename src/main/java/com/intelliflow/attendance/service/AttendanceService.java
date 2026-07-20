package com.intelliflow.attendance.service;

import com.intelliflow.attendance.dto.AttendanceDTO;
import com.intelliflow.attendance.entity.Attendance;

import java.util.List;

public interface AttendanceService {


    Attendance createAttendance(AttendanceDTO dto);


    List<Attendance> getAllAttendance();


    Attendance getAttendanceById(Long id);


    Attendance updateAttendance(Long id,
                                AttendanceDTO dto);


    void deleteAttendance(Long id);

}