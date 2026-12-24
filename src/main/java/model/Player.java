package model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, unique = true, length = 40)
    String name;

    @Column(nullable = false, unique = true, length = 100)
    String email;

    @Column(name= "registration_date")
    LocalDate registrationDate = LocalDate.now();

    @Embedded
    Address direccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "favourite_game_id")
    Game juegoFavorito;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    Set<Inscription> inscriptions;

    protected Player(){}

    public Player(Long id, String name, Address direccion, Game juegoFavorito) {
        this.id = id;
        this.name = name;
        this.direccion = direccion;
        this.juegoFavorito = juegoFavorito;
        this.inscriptions = new HashSet<>();
    }


}
