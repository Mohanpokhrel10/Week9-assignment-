import java.util.Arrays;
import java.util.List;

public class HotelRegistrationsDataSource extends TouristDataSource {

    public HotelRegistrationsDataSource() {
        super("Kathmandu Hotels Registrations");
    }

    @Override
    public List<String> fetchData() throws DataSourceAccessException {
        if (sourceName.contains("Hotels") && Math.random() < 0.2) {
            throw new AuthenticationFailedException("Hotel API authentication failed! Did someone forget the password again?");
        }
        return Arrays.asList(
            "Hotel: Yak & Yeti, Guest: Roshan Karki, NP",
            "Hotel: Annapurna, Guest: Gita Adhikari, NP",
            "Hotel: Hyatt Regency, Guest: Alice Smith, AU",
            "Hotel: Radisson, Guest: Bikram Rai, NP",
            "Hotel: Yak & Yeti, Guest: Emma Wilson, CA"
        );
    }

    public static void main(String[] args) {
        System.out.println("=== Kathmandu Hotel Registrations Test ===\n");
        HotelRegistrationsDataSource source = new HotelRegistrationsDataSource();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Attempt " + i + ":");
            try {
                List<String> data = source.fetchData();
                System.out.println("Data fetched successfully: " + data);
            } catch (AuthenticationFailedException e) {
                System.out.println("Auth Error: " + e.getMessage());
            } catch (DataSourceAccessException e) {
                System.out.println("Access Error: " + e.getMessage());
            }
            System.out.println();
        }
    }
}
