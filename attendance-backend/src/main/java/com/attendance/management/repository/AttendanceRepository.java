package com.attendance.management.repository;

import com.attendance.management.entity.Attendance;
import com.attendance.management.enums.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByEmployeeId(Long employeeId);
    List<Attendance> findByMarkedById(Long managerId);
    boolean existsByEmployeeIdAndDate(Long employeeId, LocalDate date);
    long countByEmployeeIdAndStatus(Long employeeId, AttendanceStatus status);
    List<Attendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate start, LocalDate end);
}
