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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public Address getDireccion() {
        return direccion;
    }

    public void setDireccion(Address direccion) {
        this.direccion = direccion;
    }

    public Game getJuegoFavorito() {
        return juegoFavorito;
    }

    public void setJuegoFavorito(Game juegoFavorito) {
        this.juegoFavorito = juegoFavorito;
    }

    public Set<Inscription> getInscriptions() {
        return inscriptions;
    }

    public void setInscriptions(Set<Inscription> inscriptions) {
        this.inscriptions = inscriptions;
    }
}
