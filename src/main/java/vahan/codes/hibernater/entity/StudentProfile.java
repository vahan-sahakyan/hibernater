package vahan.codes.hibernater.entity;

import lombok.*;

import javax.persistence.*;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "student")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    private Integer grade;
}


/**
 * create table student_profile
 * (
 * id         bigserial primary key,
 * student_id bigserial not null unique references student (id),
 * grade      int       not null
 * );
 */