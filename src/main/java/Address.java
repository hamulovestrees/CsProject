import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;


    }
}
