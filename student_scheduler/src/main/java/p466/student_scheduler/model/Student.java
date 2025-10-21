package p466.student_scheduler.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

   @Id
   @Column(length = 10)
   private String uid;
   
   @Column(nullable = false, unique = true, length = 50)
   private String username;
   
   @Column(nullable = false, unique = true, length = 100)
   private String email;
   
   private String firstName;
   private String lastName;
   private String password;
   
   public String getUid() { return uid; }
   public void setUid(String uid) { this.uid = uid; }
   
   public String getUsername() { return username; }
   public void setUsername(String username) { this.username = username; }
   
   public String getEmail() { return email; }
   public void setEmail(String email) { this.email = email; }
   
   public String getFirstName() { return firstName; }
   public void setFirstName(String firstName) { this.firstName = firstName; }
   
   public String getLastName() { return lastName; }
   public void setLastName(String lastName) { this.lastName = lastName; }
   
   public String getPassword() { return password; }
   public void setPassword(String password) { this.password = password; }
}
