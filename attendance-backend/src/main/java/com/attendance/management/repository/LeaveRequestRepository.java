package com.attendance.management.repository;

import com.attendance.management.entity.LeaveRequest;
import com.attendance.management.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByUserId(Long userId);

    @Query("SELECT l FROM LeaveRequest l WHERE l.user.manager.id = :managerId AND l.status = :status")
    List<LeaveRequest> findByManagerIdAndStatus(@Param("managerId") Long managerId,
                                                 @Param("status") LeaveStatus status);

    @Query("SELECT l FROM LeaveRequest l WHERE l.user.manager.id = :managerId")
    List<LeaveRequest> findByManagerId(@Param("managerId") Long managerId);
}
