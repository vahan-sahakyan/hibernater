package vahan.codes.hibernater.dao;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.hibernate.Session;
import vahan.codes.hibernater.dto.PaymentFilter;
import vahan.codes.hibernater.dto.QPredicate;
import vahan.codes.hibernater.entity.Payment;
import vahan.codes.hibernater.entity.QUser;
import vahan.codes.hibernater.entity.User;

import java.util.Collections;
import java.util.List;

import static vahan.codes.hibernater.entity.QCompany.company;
import static vahan.codes.hibernater.entity.QPayment.payment;
import static vahan.codes.hibernater.entity.QUser.user;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserDao {

    private static final UserDao INSTANCE = new UserDao();


    public List<User> findAll(Session session) {
        return Collections.emptyList();
    }

    public List<User> findAllByFirstName(Session session, String firstName) {
        return Collections.emptyList();
    }

    public List<User> findLimitedUsersOrderedByBirthday(Session session, int limit) {
        return Collections.emptyList();
    }

    public List<User> findAllByCompanyName(Session session, String companyName) {
        return Collections.emptyList();
    }

    public List<Payment> findAllPaymentsByCompanyName(Session session, String companyName) {
        return Collections.emptyList();
    }

    public Double findAveragePaymentAmountByFirstAndLastNames(Session session, PaymentFilter filter) {
        return Double.NaN;
    }

    public List<Tuple> findCompanyNamesWithAvgUserPaymentsOrderedByCompanyName(Session session) {
        return Collections.emptyList();
    }

    public List<Tuple> isItPossible(Session session) {
        return Collections.emptyList();
    }

    public static UserDao getInstance() {
        return INSTANCE;
    }
}