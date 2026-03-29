package Login_Create.entity;

import jakarta.persistence.*;

@Entity
@lombok.Getter
@lombok.Setter
@lombok.NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    // set column as unique
    @Column(unique = true)
    private String email;


    private String username;
    private String password;




}
