package vahan.codes.hibernater;

import org.hibernate.cfg.Configuration;
import vahan.codes.hibernater.entity.User;

import java.time.LocalDate;

public class HibernateRunner {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure();

//        configuration.addAnnotatedClass(User.class);
//        configuration.setPhysicalNamingStrategy(new CamelCaseToUnderscoresNamingStrategy());
        try (var sessionFactory = configuration.buildSessionFactory()) {
            var session = sessionFactory.openSession();
            session.beginTransaction();

            session.save(User.builder()
                    .username("vahan.codes@gmail.com")
                    .firstname("Vahan")
                    .lastname("Sahakyan")
                    .birthDate(LocalDate.of(1996, 3, 14))
                    .age(23)
                    .build());

            session.getTransaction().commit();
        }
    }
}
