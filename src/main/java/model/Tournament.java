package model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "tournaments")
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal cuota;

    @Column(name = "available_spots", nullable = false)
    private int availableSpots;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "game_id")
    private Game game;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Inscription> inscriptions = new HashSet<>();


    protected Tournament() {
    }

    public Tournament(Long id, String name, LocalDate date,
                      BigDecimal cuota, int availableSpots, Game game) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.cuota = cuota;
        this.availableSpots = availableSpots;
        this.game = game;
    }


}