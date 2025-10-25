package com.SafeRoute.safepath.incident;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
;
@Repository
public interface SafeRepository  extends JpaRepository<SafeModal, Long> {


  // @Query(value = "SELECT * FROM incidents i WHERE " + "(6371 * acos(cos(radians(:lat)) * cos(radians(i.lat)) * " + "cos(radians(i.lng) - radians(:lng)) + sin(radians(:lat)) * " + "sin(radians(i.lat)))) < :distance", nativeQuery = true)

    @Query(value = "SELECT * FROM incidents i WHERE " +
            "(6371 * acos( LEAST(1.0, cos(i.lat * (3.14159 / 180)) * cos(:lat * (3.14159 / 180)) * " +
            "cos((:lng * (3.14159 / 180)) - (i.lng * (3.14159 / 180))) + " +
            "sin(i.lat * (3.14159 / 180)) * sin(:lat * (3.14159 / 180))) )) < :distance", nativeQuery = true)
    List<SafeModal> findIncidentWithDist(
        @Param("lat") double lat,
        @Param("lng") double lng,
        @Param ("distance") double distance
    );
}
