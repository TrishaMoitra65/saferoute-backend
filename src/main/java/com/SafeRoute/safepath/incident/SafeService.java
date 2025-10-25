package com.SafeRoute.safepath.incident;

import com.SafeRoute.safepath.dto.IncidentDto;
import com.SafeRoute.safepath.exception.ResourceNotFoundException;
import com.SafeRoute.safepath.user.User;
import com.SafeRoute.safepath.user.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class SafeService {
    @Autowired
    private SafeRepository safeRepository;
    @Autowired
    private UserRepo userRepo;

//    public SafeModal createIncident(IncidentDto incident){
//       User user= userRepo.findById(incident.getUserId()).orElseThrow(() -> new RuntimeException("User not found with id:" +incident.getUserId()));
//
//       SafeModal incidentNew = new SafeModal();
//       incidentNew.setDescription(incident.getDescription());
//       incidentNew.setType(incident.getType());
//       incidentNew.setLat(incident.getLat());
//       incidentNew.setLng(incident.getLng());
//
//       incidentNew.setUser(user);
//
//       return  safeRepository.save(incidentNew);
//
//    }

    public SafeModal createIncident(IncidentDto incidentDto, String userEmail) {
        // Service uses the secure email to find the user.
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        SafeModal incidentNew = new SafeModal();
       incidentNew.setDescription(incidentDto.getDescription());
       incidentNew.setType(incidentDto.getType());
       incidentNew.setLat(incidentDto.getLat());
       incidentNew.setLng(incidentDto.getLng());

       incidentNew.setUser(user);

       return  safeRepository.save(incidentNew);

    }

    public List<SafeModal> getAll(){
        return safeRepository.findAll();
    }

    public Boolean  deleteById(Long id){
        if (safeRepository.existsById(id)) {
            safeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<SafeModal> getById(Long id){
        return  safeRepository.findById(id);
    }

    public SafeModal updateById( Long id, IncidentDto incident){
        SafeModal existingId = safeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Incident not Found with ID"+ id));
       existingId.setType(incident.getType());
       existingId.setDescription(incident.getDescription());
       existingId.setLat(incident.getLat());
       existingId.setLng(incident.getLng());

       return safeRepository.save(existingId);
    }

    public int safetyScore(double lat,double lng){
           double radiusInKm = 0.5;
           List<SafeModal> allNearbyIncident=safeRepository.findIncidentWithDist(lat,lng,radiusInKm);
             
           if(allNearbyIncident.isEmpty()){
            return 10;
           }
         double dangerScore =0.0;
         for(SafeModal incident:allNearbyIncident){
            int weight=0;
            if(incident.getType().equalsIgnoreCase("Harassment")){
                weight=10;
            }
            else if(incident.getType().equalsIgnoreCase("Suspicious Activity")){
                weight=5;
            }
            else if(incident.getType().equalsIgnoreCase("Safety Hazard")){
                weight=3;
            }
            else{
                weight=2;
            }

            long daysOld = ChronoUnit.DAYS.between(incident.getCreatedAt(), Instant.now());
            double decayFactor = Math.max(0, 1.0 - (daysOld / 180.0)); 
            dangerScore += weight * decayFactor;
        }
               int safetyScore;
            if (dangerScore <= 5) {
        safetyScore = 9; // One minor incident
    } else if (dangerScore <= 15) {
        safetyScore = 8; // One major or a few minor incidents
    } else if (dangerScore <= 30) {
        safetyScore = 7; // Multiple serious incidents
    } else if (dangerScore <= 50) {
        safetyScore = 6;
    } else if (dangerScore <= 75) {
        safetyScore = 5;
    } else if (dangerScore <= 100) {
        safetyScore = 4;
    } else if (dangerScore <= 150) {
        safetyScore = 3;
    } else if (dangerScore <= 200) {
        safetyScore = 2;
    } else {
        safetyScore = 1; // Very high number of reports
    }


             return safetyScore;
         }

         // In your UserService.java



    }

