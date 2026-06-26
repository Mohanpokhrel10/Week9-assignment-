import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UniqueVisitorCounter implements DataProcessor {

    @Override
    public List<String> process(List<String> rawData) throws DataProcessingException {
        if (rawData.isEmpty()) {
            throw new EmptyDataException("No raw data to process! Did all tourists go missing?");
        }

        Set<String> uniqueNames = new HashSet<>();

        for (String entry : rawData) {
            String nameSection = null;
            if (entry.contains("Visitor: ")) {
                nameSection = entry.replace("Visitor: ", "").trim();
            } else if (entry.contains("Guest: ")) {
                int guestIndex = entry.indexOf("Guest: ") + 7;
                nameSection = entry.substring(guestIndex).trim();
            }
            if (nameSection != null) {
                String name = nameSection.split(",")[0].trim();
                uniqueNames.add(name);
            }
        }

        List<String> result = new ArrayList<>();
        result.add("Unique Visitors: " + uniqueNames.size());
        return result;
    }

    public static void main(String[] args) {
        UniqueVisitorCounter counter = new UniqueVisitorCounter();

        System.out.println("=== UniqueVisitorCounter Test ===\n");

        System.out.println("Test 1: Empty data");
        try {
            counter.process(new ArrayList<>());
        } catch (EmptyDataException e) {
            System.out.println("Empty Data Error: " + e.getMessage());
        } catch (DataProcessingException e) {
            System.out.println("Processing Error: " + e.getMessage());
        }

        System.out.println("\nTest 2: Valid data");
        List<String> sampleData = Arrays.asList(
            "Visitor: Ram Shrestha, NP",
            "Visitor: Ram Shrestha, NP",
            "Guest: Hotel: Yak & Yeti, Guest: Gita Adhikari, NP",
            "Visitor: James Brown, USA"
        );
        try {
            List<String> result = counter.process(sampleData);
            System.out.println("Result: " + result);
        } catch (DataProcessingException e) {
            System.out.println("Processing Error: " + e.getMessage());
        }
    }
}
