import java.util.*;

class Country {
    private String code;
    private String name;

    Country(String code, String name) { this.code = code; this.name = name; }
    String getCode() { return code; }
    String getName() { return name; }
    public String toString() { return code + " - " + name; }
}

class CountryService {
    private Map<String, Country> countries = new HashMap<>();
    void addCountry(Country country) { countries.put(country.getCode(), country); }
    Country findCountryByCode(String code) { return countries.get(code); }
    List<Country> getAllCountries() { return new ArrayList<>(countries.values()); }
}

public class CountryJpaExamples {
    public static void main(String[] args) {
        CountryService service = new CountryService();
        service.addCountry(new Country("IN", "India"));
        service.addCountry(new Country("US", "United States"));
        System.out.println("All countries: " + service.getAllCountries());
        System.out.println("Find IN: " + service.findCountryByCode("IN"));
        System.out.println("Add country completed using service style similar to Spring Data JPA");
    }
}
