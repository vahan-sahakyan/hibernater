package vahan.codes.hibernater.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import vahan.codes.hibernater.converter.BirthDateConverter;
import vahan.codes.hibernater.entity.Company;
import vahan.codes.hibernater.entity.User;

public class HibernateUtil {
    public static SessionFactory buildSessionFactory() {
        Configuration configuration = new Configuration();
        configuration.configure();
        configuration.addAttributeConverter(new BirthDateConverter(), true);
        // configuration.setPhysicalNamingStrategy(new CamelCaseToUnderscoresNamingStrategy());
        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(Company.class);
        return configuration.buildSessionFactory();
    }
}
