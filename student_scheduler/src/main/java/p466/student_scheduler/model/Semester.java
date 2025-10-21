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
   @Column(nullable = false, unique = true)
   private String code;
   @Column(nullable = false)
   private String name;
   private LocalDate start_date;
   private LocalDate end_date;

   public Long getID() {
      return id;
   }
   public void setID(Long id) {
      this.id = id;
   }

   public String getCode() {
      return code;
   }
   public void setCode(String code) {
      this.code = code;
   }

   public String getName() { 
      return name;
   }
   public void setName(String name) { 
      this.name = name;
   }
      
   public LocalDate getStartDate() { 
      return start_date; 
   }
   public void setStartDate(LocalDate start_date) { 
      this.start_date = start_date; 
   }

   public LocalDate getEndDate() { 
      return end_date; 
   }
   public void setEndDate(LocalDate end_date) { 
      this.end_date = end_date; 
   }
}