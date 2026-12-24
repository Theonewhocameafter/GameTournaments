package model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, unique = true, length = 80)
    String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    GameCathegory cathegory;

    @Column(name="rental_Price", precision = 5, scale = 2, nullable = false)
    BigDecimal rentalPrice;

    @Transient
    boolean pinned;

    protected Game(){
    }

    public Game(Long id, String name, GameCathegory cathegory, BigDecimal rentalPrice) {
        this.id = id;
        this.name = name;
        this.cathegory = cathegory;
        this.rentalPrice = rentalPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GameCathegory getCathegory() {
        return cathegory;
    }

    public void setCathegory(GameCathegory cathegory) {
        this.cathegory = cathegory;
    }

    public BigDecimal getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(BigDecimal rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }
}
