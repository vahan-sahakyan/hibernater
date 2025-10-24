package vahan.codes.hibernater.model;

public record JsonPlaceholderUser(
        Long id,
        String name,
        String username,
        String email,
        String phone,
        String website,
        Address address,
        Company company
) {

    public record Address(
            String street,
            String suite,
            String city,
            String zipcode,
            Geo geo
    ) {
    }

    public record Geo(
            String lat,
            String lng
    ) {
    }

    public record Company(
            String name,
            String catchPhrase,
            String bs
    ) {
    }
}
