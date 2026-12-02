package kh.edu.istad.mytestrestapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "instructors")
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 30, nullable = false)
    private String name;
    @Column(nullable = false)
    private Integer age;
    @Column(length = 12, nullable = false)
    private String phoneNumber;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;

}
