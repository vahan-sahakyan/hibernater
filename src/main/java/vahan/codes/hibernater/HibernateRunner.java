package vahan.codes.hibernater;

import vahan.codes.hibernater.entity.User;
import vahan.codes.hibernater.util.HibernateUtil;
import vahan.codes.hibernater.util.TestDataImporter;

public class HibernateRunner {
    public static void main(String[] args) {
        try (var sf = HibernateUtil.buildSessionFactory()) {
            var s = sf.openSession();
            TestDataImporter.importData(sf);
            s.beginTransaction();

            s.enableFetchProfile("withCompany");
            var user = s.get(User.class, 1L);

            System.out.println(user.getCompany().getName());

            s.getTransaction().commit();
        }
    }
}
