package org.example.lab10.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "JOB-POST MODEL(title cannot be empty)")
    @Size(min = 4, message = "JOB-POST MODEL(title length must be more than 4)")
    @Column(columnDefinition = "varchar(50) not null")
    private String title;


    @NotEmpty(message = "JOB-POST MODEL(description cannot be empty)")
    @Column(columnDefinition = "varchar(255) not null")
    private String description;

    @NotEmpty(message = "JOB-POST MODEL(location cannot be null)")
    @Column(columnDefinition = "varchar(50) not null")
    private String location;


    @NotNull(message = "JOB-POST MODEL(salary cannot be null)")
    @PositiveOrZero(message = "JOB-POST MODEL(salary cannot be negative)")
    @Column(columnDefinition = "DOUBLE not null CHECK (salary >= 0)")
    private Double salary;


    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate postingDate;
}
