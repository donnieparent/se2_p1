package p466.student_scheduler.model;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="semester")
public class Semester {
   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   private String code;
   private String name;
   
   @Column(name = "start_date", nullable = false)
   private LocalDate startDate;
   @Column(name = "end_date", nullable = false)
   private LocalDate endDate;

   public Long getId() { return id; }
   public String getCode() { return code; }
   public String getName() { return name; }
   public LocalDate getStartDate() { return startDate; }
   public LocalDate getEndDate() { return endDate; }
}