package br.com.danielbattisti.api_cursos.modules.course.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;
import java.util.UUID;

@Entity(name = "course")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseEntity {

    @Id()
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Length(min = 3, max = 50)
    private String name;

    @ManyToOne()
    @JoinColumn(name = "category_id", insertable = false, updatable = false)
    private CategoryEntity category;


    @Column(name = "category_id", nullable = false)
    private UUID categoryEntity;

    @ManyToOne()
    @JoinColumn(name = "teacher_id", insertable = false, updatable = false)
    private TeacherEntity teacher;


    @Column(name= "teacher_id", nullable = false)
    private UUID teacherEntity;

    private boolean active;

    @CreationTimestamp()
    private LocalDate created_at;

    @UpdateTimestamp()
    private LocalDate updated_at;

}
