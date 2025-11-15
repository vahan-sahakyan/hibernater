package vahan.codes.hibernater;

import org.hibernate.SessionFactory;
import vahan.codes.hibernater.entity.User;
import vahan.codes.hibernater.util.HibernateUtil;

import java.util.HashMap;
import java.util.Map;

public class HibernateRunner {
    public static void main(String[] args) {
        Map<String, User> m = new HashMap<>();

        try (var sessionFactory = HibernateUtil.buildSessionFactory()) {
            handleSession(sessionFactory, m);
        }
    }

    private static void handleSession(SessionFactory sf, Map<String, User> m) {
        var s = sf.openSession();
        s.beginTransaction();

        m.put("u2", s.get(User.class, 20));

        var u2 = m.get("u2");

        if (u2 == null) return;
        System.out.println(m);

        s.getTransaction().commit();

        System.out.println(u2.getCompany().getName());

    }
}
