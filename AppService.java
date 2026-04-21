package com.smartlostfound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AppService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LostItemRepository lostItemRepository;

    @Autowired
    private FoundItemRepository foundItemRepository;

    @Autowired
    private ClaimRepository claimRepository;

    // --- User Related ---
    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
    }

    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    // --- Item Related ---
    public LostItem reportLostItem(LostItem item) {
        return lostItemRepository.save(item);
    }

    public FoundItem reportFoundItem(FoundItem item) {
        return foundItemRepository.save(item);
    }

    public List<LostItem> getAllLostItems() {
        return lostItemRepository.findAll();
    }

    public List<FoundItem> getAllFoundItems() {
        return foundItemRepository.findAll();
    }

    public Map<String, List<?>> searchItems(String keyword) {
        Map<String, List<?>> results = new HashMap<>();
        results.put("lost", lostItemRepository.findByItemNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword));
        results.put("found", foundItemRepository.findByItemNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword));
        return results;
    }

    // --- Claim Related ---
    public Claim submitClaim(Claim claim) {
        return claimRepository.save(claim);
    }

    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    public List<Claim> getClaimsByUser(Long userId) {
        return claimRepository.findByUserId(userId);
    }

    public Claim updateClaimStatus(Long claimId, String status) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus(status);
        return claimRepository.save(claim);
    }
}
