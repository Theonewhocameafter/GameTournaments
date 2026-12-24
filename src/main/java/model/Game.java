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
}
