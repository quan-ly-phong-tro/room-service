package vn.troviet.roomservice.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "owner_account_id", nullable = false, updatable = false)
    private UUID ownerAccountId;

    @Column(nullable = false, length = 32)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "monthly_rent", nullable = false, precision = 15, scale = 0)
    private BigDecimal monthlyRent;

    @Column(name = "electricity_unit_price", nullable = false, precision = 15, scale = 0)
    private BigDecimal electricityUnitPrice;

    @Column(name = "water_unit_price", nullable = false, precision = 15, scale = 0)
    private BigDecimal waterUnitPrice;
    

    protected Room() {
    }

    public Room(UUID ownerAccountId, String code, String name, BigDecimal monthlyRent,
                BigDecimal electricityUnitPrice, BigDecimal waterUnitPrice) {
        this.ownerAccountId = ownerAccountId;
        this.code = code;
        this.name = name;
        this.monthlyRent = monthlyRent;
        this.electricityUnitPrice = electricityUnitPrice;
        this.waterUnitPrice = waterUnitPrice;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMonthlyRent() {
        return monthlyRent;
    }

    public BigDecimal getElectricityUnitPrice() {
        return electricityUnitPrice;
    }

    public BigDecimal getWaterUnitPrice() {
        return waterUnitPrice;
    }
}
