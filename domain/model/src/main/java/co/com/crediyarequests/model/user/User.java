package co.com.crediyarequests.model.user;
import lombok.*;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private String name;
    private  String lastname;
    private String email;
    private String documentIdentification;

}
