package inspringboot.schoolmanagement.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@Table
@Getter
@Setter
@NoArgsConstructor
public class Address {


    @Id
    private Integer id ;

    private String area ;

    private String street ;

    private String buildingNumber ;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher ;
}

