package org.example.lab10.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotNull(message = "JOB-APPLICATION MODEL(user id cannot be null)")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "JOB-APPLICATION MODEL(job post id cannot be null)")
    @Column(columnDefinition = "int not null")
    private Integer jobPostId;
}
