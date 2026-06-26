import java.util.ArrayList;
import java.util.List;

public class TourismReportGenerator {

    public static void generateOverallReport(List<TouristDataSource> dataSources, DataProcessor processor) {
        System.out.println("Generating overall tourism report...\n");

        for (TouristDataSource dataSource : dataSources) {
            List<String> fetchedData = null;

            try {
                fetchedData = dataSource.fetchData();
                System.out.println("Data from " + dataSource.sourceName + ": " + fetchedData);

            } catch (DataSourceAccessException e) {
                System.out.println("Could not fetch data from " + dataSource.sourceName + ": " + e.getMessage() + ". Skipping this source.");
                if (e.getCause() != null) {
                    System.out.println("Reason: " + e.getCause().getMessage());
                }
                System.out.println("Data handling from " + dataSource.sourceName + " completed.");
                continue;

            } finally {
                if (fetchedData != null) {
                    System.out.println("Data handling from " + dataSource.sourceName + " completed.");
                }
            }

            try {
                List<String> processed = processor.process(fetchedData);
                System.out.println("Processed result: " + processed);
            } catch (DataProcessingException e) {
                System.out.println("Error processing data from " + dataSource.sourceName + ": " + e.getMessage() + ". Skipping this data.");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("    Nepal Tourism Board - Data Report System   ");


        List<TouristDataSource> sources = new ArrayList<>();
        sources.add(new AirportArrivalsDataSource());
        sources.add(new HotelRegistrationsDataSource());
        sources.add(new AirportArrivalsDataSource());
        sources.add(new HotelRegistrationsDataSource());

        UniqueVisitorCounter counter = new UniqueVisitorCounter();

        generateOverallReport(sources, counter);

        System.out.println("Report generation completed.");
      
    }
}
