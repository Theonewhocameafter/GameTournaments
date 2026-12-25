import dao.*;
import model.*;
import util.HibernateUtil;

// simple main to try the app

private static final Scanner SC = new Scanner(System.in);

private static final GameDao gameDao =
        new GameDaoImp(HibernateUtil.getSessionFactory());
private static final PlayerDao playerDao =
        new PlayerDaoImp(HibernateUtil.getSessionFactory());
private static final TournamentDao tournamentDao =
        new TournamentDaoImp(HibernateUtil.getSessionFactory());
private static final InscriptionDao inscriptionDao =
        new InscriptionDaoImp(HibernateUtil.getSessionFactory());

void main() {
    try {
        while (true) {
            printMenu();
            try {
                int opcion = readInt("Opción: ");
                if (opcion == 0) {
                    IO.println("Saliendo...");
                    break;
                }
                dispatch(opcion);
            } catch (RuntimeException e) {
                IO.println("ERROR: " + e.getMessage());
            }
        }
    } finally {
        HibernateUtil.shutdown();
    }
}

private static void printMenu() {
    IO.println("""
            === Menú ===
            1. Crear juego
            2. Crear jugador
            3. Crear torneo
            4. Inscribir jugador en torneos
            5. Listar juegos
            6. Listar jugadores
            7. Listar torneos
            8. Buscar por nombre
            9. Eliminar
            0. Salir
            """);
}

private static void dispatch(int opcion) {
    switch (opcion) {
        case 1 -> crearJuego();
        case 2 -> crearJugador();
        case 3 -> crearTorneo();
        case 4 -> inscribir();
        case 5 -> listarJuegos();
        case 6 -> listarJugadores();
        case 7 -> listarTorneos();
        case 8 -> buscarPorNombre();
        case 9 -> eliminar();
        default -> IO.println("Opción no válida");
    }
}


private static void crearJuego() {
    String name = readLine("Nombre: ");
    IO.println("Categoría: 1) ESTRATEGIA 2) CARTAS 3) ROL");
    int cat = readInt("Opción: ");
    GameCathegory cathegory = GameCathegory.values()[cat - 1];
    BigDecimal price = readBigDecimal("Precio alquiler: ");

    Game game = gameDao.save(new Game(name, cathegory, price));
    IO.println("Juego creado id=" + game.getId());
}

private static void crearJugador() {
    String name = readLine("Nombre: ");
    String email = readLine("Email: ");
    String street = readLine("Calle: ");
    String city = readLine("Ciudad: ");
    int zip = readInt("CP: ");
    long gameId = readLong("ID juego favorito (0 = ninguno): ");

    Game fav = gameId == 0
            ? null
            : gameDao.findById(gameId).orElse(null);

    Player player = new Player(name, new Address(street, city, zip), fav);
    player.setEmail(email);
    Player saved = playerDao.save(player);
    IO.println("Jugador creado id=" + saved.getId());
}

private static void crearTorneo() {
    String name = readLine("Nombre: ");
    LocalDate date = LocalDate.parse(readLine("Fecha (YYYY-MM-DD): "));
    BigDecimal cuota = readBigDecimal("Cuota: ");
    int spots = readInt("Plazas: ");
    long gameId = readLong("ID juego: ");

    Game game = gameDao.findById(gameId)
            .orElseThrow(() -> new IllegalArgumentException("Juego no encontrado"));

    Tournament tournament =
            tournamentDao.save(new Tournament(name, date, cuota, spots, game));
    IO.println("Torneo creado id=" + tournament.getId());
}

private static void inscribir() {
    long playerId = readLong("ID jugador: ");
    String raw = readLine("IDs torneos separados por coma: ");
    List<Long> ids = Arrays.stream(raw.split(","))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .map(Long::valueOf)
            .toList();
    boolean paid = readBoolean("¿Pagado? (s/n): ");

    inscriptionDao.inscription(playerId, ids, paid);
    IO.println("Inscripción realizada");
}


private static void listarJuegos() {
    gameDao.findAll().forEach(g -> IO.println(
            g.getId() + " | " + g.getName()
                    + " | " + g.getCathegory()
                    + " | " + g.getRentalPrice()));
}

private static void listarJugadores() {
    playerDao.findAll().forEach(p -> IO.println(
            p.getId() + " | " + p.getName()
                    + " | " + p.getEmail()));
}

private static void listarTorneos() {
    tournamentDao.findAll().forEach(t -> IO.println(
            t.getId() + " | " + t.getName()
                    + " | " + t.getDate()
                    + " | plazas=" + t.getAvailableSpots()
                    + " | cuota=" + t.getCuota()));
}


private static void buscarPorNombre() {
    int tipo = readInt("Tipo (1 juego, 2 jugador, 3 torneo): ");
    String name = readLine("Nombre: ");

    switch (tipo) {
        case 1 -> gameDao.findByName(name).ifPresentOrElse(
                g -> IO.println("Juego: " + g.getName()
                        + " [" + g.getCathegory() + "] " + g.getRentalPrice()),
                () -> IO.println("No encontrado"));
        case 2 -> playerDao.findByName(name).ifPresentOrElse(
                p -> IO.println("Jugador: " + p.getName()
                        + " <" + p.getEmail() + ">"),
                () -> IO.println("No encontrado"));
        case 3 -> tournamentDao.findByName(name).ifPresentOrElse(
                t -> IO.println("Torneo: " + t.getName()
                        + " (" + t.getDate() + ") plazas=" + t.getAvailableSpots()),
                () -> IO.println("No encontrado"));
        default -> IO.println("Tipo no válido");
    }
}


private static void eliminar() {
    int tipo = readInt("Tipo (1 juego, 2 jugador, 3 torneo): ");
    long id = readLong("ID: ");

    switch (tipo) {
        case 1 -> gameDao.delete(id);
        case 2 -> playerDao.delete(id);
        case 3 -> tournamentDao.delete(id);
        default -> IO.println("Tipo no válido");
    }
    IO.println("Eliminado");
}


private static String readLine(String prompt) {
    IO.print(prompt);
    return SC.nextLine().trim();
}

private static int readInt(String prompt) {
    return Integer.parseInt(readLine(prompt));
}

private static long readLong(String prompt) {
    return Long.parseLong(readLine(prompt));
}

private static BigDecimal readBigDecimal(String prompt) {
    return new BigDecimal(readLine(prompt));
}
// ignore
private static boolean readBoolean(String prompt) {
    return readLine(prompt).equalsIgnoreCase("s");
}