package in.project_1.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class Enquiry {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Integer enqId;

     private String stuName;
     private String stuPho;
     private String classMode;
     private String enqStatus;

     @ManyToOne
     @JoinColumn(name = "course_id")
     private Course course;
     @ManyToOne
     @JoinColumn(name = "counselor_id")
     private Counselor counselor;
     @CreationTimestamp
     private LocalDate createdAt;
     @UpdateTimestamp
     private LocalDate updatedAt;
}
