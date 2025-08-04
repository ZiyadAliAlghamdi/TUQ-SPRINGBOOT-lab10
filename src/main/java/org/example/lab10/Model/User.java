package org.example.lab10.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "USER MODEL(name cannot be empty)")
    @Size(min = 4, message = "USER MODEL(name length should be at least 4 chars length)")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "USER MODEL(name must contains chars only)")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;


    @Email(message = "USER MODEL(mail should have valid value)")
    @Column(columnDefinition = "varchar(40) not null unique")
    private String mail;


    @NotEmpty(message = "USER MODEL(password cannot be empty)")
    @Column(columnDefinition = "varchar(40) not null")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d$@$!%*?&#]{6,}$", message = "USER MODEL(password must be secure)")
    private String password;


    @NotNull(message = "USER MODEL(age cannot be null)")
    @Min(value = 21, message = "USER MODEL(age must be more than 21)")
    @Column(columnDefinition = "int not null CHECK(age >= 21)")
    private Integer age;

    @NotEmpty(message = "USER MODEL(role cannot be empty)")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$")
    @Column(columnDefinition = "varchar(20) not null CHECK (role IN ('JOB_SEEKER','EMPLOYER'))")
    private String role;

}
