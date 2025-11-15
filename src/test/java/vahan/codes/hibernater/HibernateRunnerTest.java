package vahan.codes.hibernater;

import lombok.Cleanup;
import org.hibernate.query.Query;
import org.junit.jupiter.api.Test;
import vahan.codes.hibernater.entity.*;
import vahan.codes.hibernater.util.HibernateUtil;

import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HibernateRunnerTest {
    static final String COURSE_NAME = "Java Enterprise";
    static final List<String> USERNAMES = List.of("bob", "charlie", "frank", "ivan", "leo", "oscar", "ruth");
    static final List<Integer> GRADES = List.of(7, 2, 9, 5, 0, 1, 5);

    @Test
    public void checkHQL() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        String name = "Vahan";
        var users = s.createNamedQuery("findUserByNameAndCompany")
                .setParameter("firstname", name)
                .setParameter("company", "Yandex")
                .list();

        users.forEach(System.out::println);

        s.getTransaction().commit();
    }

    @Test
    public void checkInheritance() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

//        var company = Company.builder()
//                .name("Yandex")
//                .build();
//
//        s.save(company);
//
//        var programmer = Programmer.builder()
//                .username("vahan@gmail.com")
//                .language(Language.JAVA)
//                .company(company)
//                .build();
//
//        s.save(programmer);
//
//        var manager = Manager.builder()
//                .username("peter@gmail.com")
//                .project(COURSE_NAME)
//                .company(company)
//                .build();
//
//        s.save(manager);
//
//        s.flush();
//        s.clear();
//
//        var p1 = s.get(Programmer.class, 1L);
//        var m1 = s.get(User.class, 2L);
//
//        System.out.println(p1);
//        System.out.println(m1);

        s.getTransaction().commit();
    }

    @Test
    public void checkTestDB() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        var company = Company.builder()
                .name("Yandex")
                .build();

        s.save(company);

        s.getTransaction().commit();
    }

    @Test
    public void testGetStudentsByCourse() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Course course = s.get(Course.class, 1L);

        List<Student> students = course.getStudents();

        assertEquals(course, students.get(0).getCourse());

        System.out.println(students.get(0).getCourse().getStudents());
        System.out.println(course);

        students.forEach(System.out::println);

        s.getTransaction().commit();
    }


    @Test
    public void testAddOneStudentToCourse() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Course course = s.get(Course.class, 1L);
        if (course == null) return;

        Student studentToAdd = Student.builder()
                .course(course)
                .username("studentToAdd")
                .build();

        StudentProfile sp = StudentProfile.builder()
                .student(studentToAdd)
                .grade(9)
                .build();

        System.out.println(course);

        s.save(studentToAdd);
        s.save(sp);

        s.getTransaction().commit();
    }

    @Test
    public void testDeleteLowPerformers() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Course course = s.get(Course.class, 1L);
        if (course == null) return;

        List<Student> students = course.getStudents();

        List<Student> lowPerformers = students
                .stream()
                .filter(st -> st.getStudentProfile().getGrade() < 6)
                .toList();

        System.out.println(course);

        lowPerformers.forEach(System.out::println);
        lowPerformers.forEach(s::delete);

        s.getTransaction().commit();
    }

    @Test
    public void testAssignStudentProfile() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Course course = s.get(Course.class, 1L);
        if (course == null) return;

        List<Student> students = course.getStudents();

        for (int i = 0; i < students.size(); i++) {
            var st = students.get(i);
            StudentProfile sp = StudentProfile.builder()
                    .student(st)
                    .grade(GRADES.get(i))
                    .build();
            s.save(sp);
        }

        s.getTransaction().commit();
    }

    @Test
    public void testAddStudentsToCourse() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Course course = s.get(Course.class, 1L);
        if (course == null) return;

        for (String n : USERNAMES) {
            Student st = Student.builder()
                    .course(course)
                    .username(n)
                    .build();
            s.save(st);
        }

        s.getTransaction().commit();
    }

    @Test
    public void testDeleteCourse() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        String hql = String.format("FROM Course WHERE name = '%s'", COURSE_NAME);
        Query<Course> query = s.createQuery(hql, Course.class);
        List<Course> res = query.getResultList();
        if (!res.isEmpty()) {
            System.out.println("Deleting Course '" + COURSE_NAME + "'");
            Course course = res.get(0);
            System.out.println(course);
            s.delete(course);
        }
        s.getTransaction().commit();
    }

    @Test
    public void testCreateCourseIfNotExists() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        String hql = String.format("FROM Course WHERE name = '%s'", COURSE_NAME);
        Query<Course> query = s.createQuery(hql, Course.class);
        List<Course> res = query.getResultList();
        if (res.isEmpty()) {
            System.out.println("Creating Course '" + COURSE_NAME + "'");
            Course course = Course.builder().id(1L).name(COURSE_NAME).build();
            System.out.println(course);
            s.save(course);
        }
        s.getTransaction().commit();
    }

    @Test
    public void checkManyToMany() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        Chat chat = Chat.builder().name("prs").build();
        User user = User.builder().username("Vahan").build();
        UserChat userChat = new UserChat();

        userChat.setCreatedAt(Instant.now());
        userChat.setCreatedBy("Vahan");

        s.save(user);
        s.save(chat);

        userChat.setChat(chat);
        userChat.setUser(user);

        s.save(userChat);

        s.getTransaction().commit();
    }

    @Test
    public void checkOneToOne() {
        @Cleanup var sf = HibernateUtil.buildSessionFactory();
        @Cleanup var s = sf.openSession();
        s.beginTransaction();

        User user = User.builder()
                .username("vahan+1@gmail.com")
                .build();

        Profile profile = Profile.builder()
                .language("AM")
                .street("Komitas")
                .build();

        s.save(user);

        profile.setUser(user);
        s.save(profile);

        s.getTransaction().commit();
    }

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

        user.setCompany(company);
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