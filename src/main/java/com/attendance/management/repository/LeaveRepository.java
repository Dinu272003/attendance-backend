package com.attendance.management.repository;

import com.attendance.management.entity.Leave;
import com.attendance.management.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Long> {
    List<Leave> findAllByEmployeeId(Long employeeId);
    List<Leave> findAllByStatus(LeaveStatus status);
}
