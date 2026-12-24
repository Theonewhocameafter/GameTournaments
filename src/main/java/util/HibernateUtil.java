package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {

    private HibernateUtil() {
    }

    private static final SessionFactory SESSION_FACTORY = create();

    private static SessionFactory create() {

        try{
            Configuration configuration = new Configuration().configure();

            String url = requireEnv("DB_URL");
            String username = requireEnv("DB_USERNAME");
            String password = requireEnv("DB_PASSWORD");

            configuration.setProperty("hibernate.connection.url", url);
            configuration.setProperty("hibernate.connection.username", username);
            configuration.setProperty("hibernate.connection.password", password);

            return configuration.buildSessionFactory();

        } catch (Exception e) {
        throw new ExceptionInInitializerError(e);
    }

}

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    private static String requireEnv(String name) {

        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "No se ha encontrado la variable de entorno: " + name
            );
        }

        return value;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null && !SESSION_FACTORY.isClosed()) {
            SESSION_FACTORY.close();
        }
    }
}
