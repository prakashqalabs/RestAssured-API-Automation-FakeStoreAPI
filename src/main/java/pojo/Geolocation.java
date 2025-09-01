package pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Geolocation {
    private String lat;
    private String lng; // (Changed "long" → "lng" since `long` is a reserved keyword in Java)
}
