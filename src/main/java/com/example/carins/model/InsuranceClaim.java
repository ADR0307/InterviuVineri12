package com.example.carins.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class InsuranceClaim {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	

	@ManyToOne(fetch = FetchType.LAZY)
	//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
	@JoinColumn(name="car_id", nullable=false)
	private Car car;
	
	@NotNull(message = "Data constatarii trebuie completata!")
	private LocalDate claimDate;
	
	@NotNull(message = "Descrierea nu poate fi necompletata!")
	private String description;
	
	@NotNull(message = "Valoarea pagubei trebuie completata")
	private BigDecimal amount;
	
	public InsuranceClaim() {}
	public InsuranceClaim(Car car, LocalDate claimDate, String description, BigDecimal amount) {
	       this.car = car; this.claimDate = claimDate; this.description = description; this.amount = amount;
	    }
	
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id;}
	public Car getCar() { return car; }
	public void setCar(Car car) { this.car = car; }
	public LocalDate getClaimDate() { return claimDate; }
	public void setClaimDate(LocalDate claimDate) { this.claimDate = claimDate; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public BigDecimal getAmount() { return amount; }
	public void setAmount(BigDecimal amount) { this.amount = amount; }
	    

}
