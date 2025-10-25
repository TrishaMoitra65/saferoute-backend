package com.SafeRoute.safepath.incident;

import com.SafeRoute.safepath.dto.IncidentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/incidents")
public class SafeController {

    private SafeService safeService;
    @Autowired
    public SafeController(SafeService safeService){
        this.safeService=safeService;
    }

//    @PostMapping
//   public ResponseEntity<?> createIncident(@Valid @RequestBody IncidentDto incident){
//
//           SafeModal safeModal = safeService.createIncident(incident);
//           return new ResponseEntity<>(safeModal,HttpStatus.CREATED);
//
//    }

    @PostMapping
    public ResponseEntity<SafeModal> createIncident(@RequestBody IncidentDto incidentDto, Principal principal) {
        // Controller gets the user's email from the secure Principal object.
        String userEmail = principal.getName();
        // It passes the DTO and the email to the service.
        SafeModal createdIncident = safeService.createIncident(incidentDto, userEmail);
        return new ResponseEntity<>(createdIncident, HttpStatus.CREATED);
    }
    @GetMapping
   public ResponseEntity<List<SafeModal>> getAllIncidents(){
        List<SafeModal> safeModals= safeService.getAll();

            return new ResponseEntity<>(safeModals,HttpStatus.OK);
   }
    @GetMapping("/SafetyScore")
   public ResponseEntity<Map<String,Integer>> getSafetyScore(@RequestParam double lat,  @RequestParam double lng){
    int score=safeService.safetyScore(lat,lng);

    Map<String,Integer> response=new HashMap<>();
    

   response.put("safetyScore", score);

    return ResponseEntity.ok(response);
   }
   

   @DeleteMapping("/remove/{id}")
   public ResponseEntity<Void> deleteById( @PathVariable Long id){
        boolean deleted =safeService.deleteById(id);
        safeService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

   }
   @GetMapping("/{id}")
   public ResponseEntity<SafeModal> getById(@PathVariable Long id){
         Optional<SafeModal> safeModal=safeService.getById(id);

             return new ResponseEntity<>(safeModal.get(),HttpStatus.OK);

   }
   @PutMapping("/update/{id}")
    public ResponseEntity<SafeModal> updateIncident(@PathVariable Long id, @RequestBody IncidentDto incident){
        SafeModal modal=safeService.updateById(id,incident);

        return new ResponseEntity<>(modal, HttpStatus.OK);


   }

   

}
