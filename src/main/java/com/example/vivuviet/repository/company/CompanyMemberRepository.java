package com.example.vivuviet.repository.company;

import com.example.vivuviet.entity.company.CompanyMember;
import com.example.vivuviet.util.Enums.BusCompanyStatus;
import com.example.vivuviet.util.Enums.CompanyMemberRoleType;
import com.example.vivuviet.util.Enums.CompanyMemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CompanyMemberRepository extends JpaRepository<CompanyMember, UUID> {

    Optional<CompanyMember> findByCompanyIdAndUserId(UUID companyId, UUID userId);

    @Query("""
            select cm from CompanyMember cm
            join fetch cm.company c
            where cm.user.id = :userId
              and cm.status = :memberStatus
              and c.status = :companyStatus
            """)
    List<CompanyMember> findActiveMembershipsWithCompany(
            @Param("userId") UUID userId,
            @Param("memberStatus") CompanyMemberStatus memberStatus,
            @Param("companyStatus") BusCompanyStatus companyStatus);

    @Query("""
            select count(r) > 0 from CompanyMemberRole r
            join r.membership cm
            join cm.company c
            where cm.company.id = :companyId
              and cm.user.id = :userId
              and cm.status = 'ACTIVE'
              and c.status = 'ACTIVE'
              and r.id.role = :role
            """)
    boolean hasActiveRole(
            @Param("companyId") UUID companyId,
            @Param("userId") UUID userId,
            @Param("role") CompanyMemberRoleType role);
}
