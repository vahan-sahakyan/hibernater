package vahan.codes.hibernater.entity;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.List;

@Data
@Entity
@ToString(exclude = "students")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {
    @Id
    private Long id;

    private String name;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    private List<Student> students;
}
