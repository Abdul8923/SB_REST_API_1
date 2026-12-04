package in.ashokit.binding;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
// Mandatory only for xml
@NoArgsConstructor
@XmlRootElement
public class Customer {
    private String name;
    private Integer age;
    private String gender;
}

