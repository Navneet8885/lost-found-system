package com.smartlostfound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class AppController {

    @Autowired
    private AppService appService;

    // --- User Endpoints ---
    @PostMapping("/users/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            return ResponseEntity.ok(appService.registerUser(user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/users/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginDetails) {
        try {
            User user = appService.loginUser(loginDetails.getEmail(), loginDetails.getPassword());
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    // --- Item Endpoints ---
    @GetMapping("/items/lost")
    public List<LostItem> getAllLostItems() {
        return appService.getAllLostItems();
    }

    @PostMapping("/items/lost")
    public ResponseEntity<?> reportLostItem(@RequestBody LostItem lostItem) {
        try {
            return ResponseEntity.ok(appService.reportLostItem(lostItem));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/items/found")
    public List<FoundItem> getAllFoundItems() {
        return appService.getAllFoundItems();
    }

    @PostMapping("/items/found")
    public ResponseEntity<?> reportFoundItem(@RequestBody FoundItem foundItem) {
        try {
            return ResponseEntity.ok(appService.reportFoundItem(foundItem));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/items/search")
    public ResponseEntity<?> searchItems(@RequestParam String keyword) {
        try {
            Map<String, List<?>> results = appService.searchItems(keyword);
            return ResponseEntity.ok(results);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Search failed: " + e.getMessage());
        }
    }

    // --- Claim Endpoints ---
    @GetMapping("/claims")
    public List<Claim> getAllClaims() {
        return appService.getAllClaims();
    }

    @PostMapping("/claims")
    public ResponseEntity<?> createClaim(@RequestBody Claim claim) {
        try {
            return ResponseEntity.ok(appService.submitClaim(claim));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/claims/{id}/status")
    public ResponseEntity<?> updateClaimStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            return ResponseEntity.ok(appService.updateClaimStatus(id, status));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
