package com.example.vivuviet.repository.trip;

import com.example.vivuviet.entity.trip.TripIncident;
import com.example.vivuviet.util.Enums.IncidentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface TripIncidentRepository extends JpaRepository<TripIncident, UUID> {

    long countByTripId(UUID tripId);

    List<TripIncident> findAllByTripIdOrderByOpenedAtDesc(UUID tripId);

    @Query("""
            select i from TripIncident i
            join fetch i.trip t
            join fetch i.reportedBy u
            where t.route.company.id = :companyId
              and i.status in :statuses
            order by i.openedAt desc
            """)
    List<TripIncident> findOpenByCompanyId(
            @Param("companyId") UUID companyId,
            @Param("statuses") Collection<IncidentStatus> statuses);
}
