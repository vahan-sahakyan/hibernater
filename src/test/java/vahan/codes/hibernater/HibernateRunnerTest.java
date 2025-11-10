package vahan.codes.hibernater;

import lombok.Cleanup;
import org.junit.jupiter.api.Test;
import vahan.codes.hibernater.entity.Company;
import vahan.codes.hibernater.entity.User;
import vahan.codes.hibernater.util.HibernateUtil;

import java.sql.SQLException;

class HibernateRunnerTest {

    @Test
    public void checkOrphalRemoval() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();
        Company company = s.get(Company.class, 13);
        company.getUsers().removeIf(user -> user.getId().equals(15));
        s.getTransaction().commit();
    }

    @Test
    public void addNewUserAndCompany() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();
        Company company = Company.builder()
                .name("Yandex")
                .build();
        User user = User.builder()
                .username("vahan.codes+7@gmail.com")
                .build();

//        user.setCompany(company);
        company.addUser(user);

        s.save(company);
        s.getTransaction().commit();
    }

    @Test
    public void checkOneToMany() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        var c = s.get(Company.class, 13);

        System.out.println(c.getUsers());
        System.out.println();

        s.getTransaction().commit();

    }


    @Test
    void HibernateApi() throws SQLException, IllegalAccessException {
       /* var user = User.builder()
                .username("vahan+1@gmail.com")
                .firstname("Vahan")
                .lastname("Sahakyan")
                .birthDate(LocalDate.of(1996, 3, 14))
                .age(23)
                .role(Role.ADMIN)
                .build();

        var sql = """
                insert into
                %s
                (%s)
                values
                (%s)
                """;

        var tableName = Optional.ofNullable(user.getClass().getAnnotation(Table.class))
                .map(table -> table.schema() + "." + table.name())
                .orElse(user.getClass().getName());

        Field[] fields = user.getClass().getDeclaredFields();

        var columnNames = Arrays.stream(fields)
                .map(field ->
                        Optional.ofNullable(field.getAnnotation(Column.class))
                                .map(Column::name)
                                .orElse(field.getName())
                )
                .collect(Collectors.joining(", "));

        var columnValues = Arrays.stream(fields)
                .map(field -> "?")
                .collect(Collectors.joining(", "));

        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/hs_db", "vahan", "asdfasdf");
        PreparedStatement preparedStatement = connection.prepareStatement(sql.formatted(tableName, columnNames, columnValues));

        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            preparedStatement.setObject(i + 1, fields[i].get(user));
        }

        System.out.println(preparedStatement);

        preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close(); */
    }

}