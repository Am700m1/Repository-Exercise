package org.example.usersmanagmentsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must be included!")
    @Size(min = 5, message = "Name must consist of five letters or more")
    @Column(columnDefinition = "varchar(15)", nullable = false)
    private String name;


    @NotEmpty(message = "Username must be included!")
    @Size(min = 5, message = "Name must consist of five letters or more")
    @Column(columnDefinition = "varchar(15)", unique = true, nullable = false)
    private String username;


    @NotEmpty(message = "Password must be included!")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$")
    @Column(columnDefinition = "varchar(30)", unique = true, nullable = false)
    private String password;

    @NotEmpty(message = "Email must be included!")
    @Email(message = "Email must be in a valid email format!")
    @Column(columnDefinition = "varchar(40)", unique = true, nullable = false)
    private String email;

    @NotEmpty(message = "Role must be included!")
    @Pattern(regexp = "^(user|admin)$")
    @Check(constraints = "role IN ('user', 'admin')")
    private String role;

    @NotNull(message = "Age must be included!")
    @Positive(message = "Age must be positive!")
    @Min(value = 15, message = "You have to be 15 or more to register!")
    @Column(columnDefinition = "int", nullable = false)
    @Check(constraints = "age >= 15")
    private Integer age;


}
