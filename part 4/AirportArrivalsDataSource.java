import java.util.Arrays;
import java.util.List;

public class AirportArrivalsDataSource extends TouristDataSource {

    public AirportArrivalsDataSource() {
        super("Tribhuvan Airport Arrivals");
    }

    @Override
    public List<String> fetchData() throws DataSourceAccessException {
        if (sourceName.contains("Tribhuvan") && Math.random() < 0.3) {
            throw new ConnectionLostException("Airport data connection lost! Maybe a pigeon sat on the antenna?");
        }
        return Arrays.asList(
            "Visitor: Ram Shrestha, NP",
            "Visitor: Sita Tamang, NP",
            "Visitor: Elon Musk, USA",
            "Visitor: Virat Kholi, IN",
            "Visitor: , UK"
        );
    }

    public static void main(String[] args) {
        System.out.println("=== Tribhuvan Airport Data Source Test ===\n");
        AirportArrivalsDataSource source = new AirportArrivalsDataSource();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Attempt " + i + ":");
            try {
                List<String> data = source.fetchData();
                System.out.println("Data fetched successfully: " + data);
            } catch (ConnectionLostException e) {
                System.out.println("Connection Error: " + e.getMessage());
            } catch (DataSourceAccessException e) {
                System.out.println("Access Error: " + e.getMessage());
            }
            System.out.println();
        }
    }
}
