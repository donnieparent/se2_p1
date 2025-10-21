package p466.student_scheduler.model;
import jakarta.persistence.*;

@Entity
@Table(name="course")
public class Course {
   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String code;
   private String department;
   private String subject;
   private String number;
   private String title;
   private Integer credits;

   public Long getID() {
      return id;
   }

   public String getCode() {
      return code;
   }

   public String getTitle() {
      return title;
   }
}