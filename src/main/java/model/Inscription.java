package model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "inscriptions", uniqueConstraints = @UniqueConstraint(columnNames = {"player_id", "tournament_id"}))
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Column(nullable = false)
    private boolean paid;

    protected Inscription() {
    }

    public Inscription(Player player, Tournament tournament,
                       LocalDate registrationDate, boolean paid) {
        this.player = player;
        this.tournament = tournament;
        this.registrationDate = registrationDate;
        this.paid = paid;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Tournament getTournament() {
        return tournament;
    }

    public void setTournament(Tournament tournament) {
        this.tournament = tournament;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean payed) {
        paid = payed;
    }
}
