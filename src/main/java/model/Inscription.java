package model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "inscriptions", uniqueConstraints = @UniqueConstraint(columnNames = {"player_id", "tournament_id"}))
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="player_id", nullable = false)
    private Player player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="tournament_id", nullable = false)
    private Tournament tournament;

    @Column(name= "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Column(nullable = false)
    private boolean isPayed;

    protected Inscription() {
    }

    public Inscription(Long id, Player player, LocalDate registrationDate, boolean isPayed) {
        this.id = id;
        this.player = player;
        this.registrationDate = registrationDate;
        this.isPayed = isPayed;
    }


}
