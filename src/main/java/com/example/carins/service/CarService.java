package com.example.carins.service;

import com.example.carins.model.Car;
import com.example.carins.model.InsuranceClaim;
import com.example.carins.model.InsurancePolicy;
import com.example.carins.repo.CarRepository;
import com.example.carins.repo.InsuranceClaimRepository;
import com.example.carins.repo.InsurancePolicyRepository;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CarService {
	
	private static final Logger log = LoggerFactory.getLogger(CarService.class);

    private final CarRepository carRepository;
    private final InsurancePolicyRepository policyRepository;
    private final InsuranceClaimRepository claimRepository;
    
    private final Set<Long> alreadyLogged = new HashSet<>();

    public CarService(CarRepository carRepository, InsurancePolicyRepository policyRepository, InsuranceClaimRepository claimRepository) {
        this.carRepository = carRepository;
        this.policyRepository = policyRepository;
        this.claimRepository = claimRepository;
    }

    public List<Car> listCars() {
        return carRepository.findAll();
    }

    public boolean isInsuranceValid(Long carId, LocalDate date) {
        if (carId == null || date == null) return false;
        // TODO: optionally throw NotFound if car does not exist
        return policyRepository.existsActiveOnDate(carId, date);
    }
    
    public InsuranceClaim registerClaim(Long carId, LocalDate claimDate, String description, BigDecimal amount) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new IllegalArgumentException("Masina cu acest id nu a putut fi gasita: " + carId));

        InsuranceClaim claim = new InsuranceClaim();
        claim.setCar(car);
        claim.setClaimDate(claimDate);
        claim.setDescription(description);
        claim.setAmount(amount);

        return claimRepository.save(claim);
    }

    public List<InsuranceClaim> getCarHistory(Long carId) {
        if (!carRepository.existsById(carId)) {
            throw new IllegalArgumentException("Masina cu acest id nu a putut fi gasita: " + carId);
        }
        return claimRepository.findByCarIdOrderByClaimDateAsc(carId);
    }
    
    @Scheduled(fixedRate = 300000)
    public void checkExpiredPolicies() {
        LocalDate today = LocalDate.now();

        List<InsurancePolicy> expired = policyRepository.findAll().stream()
                .filter(p -> p.getEndDate() != null)
                .filter(p -> p.getEndDate().isEqual(today))
                .toList();

        for (InsurancePolicy policy : expired) {
            if (!alreadyLogged.contains(policy.getId())) {
                log.info("Policy {} for car {} expired on {}",
                        policy.getId(),
                        policy.getCar().getId(),
                        policy.getEndDate());
                alreadyLogged.add(policy.getId());
            }
        }
    }
}
