package p466.student_scheduler.model;
import jakarta.persistence.*;

@Entity
@Table(name="section")
public class Section {
   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "course_id")
   private Course course;
   @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "sem_id")
   private Semester semester;
   @Column(name = "section_number")
   private Integer sectionNumber;
}