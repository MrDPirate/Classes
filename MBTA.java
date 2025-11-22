import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class MBTA {
    HashMap<String, List<String>> subway = new HashMap<>();
         {
            subway.put("Red", Arrays.asList(
                    "South Station",
                    "Park Street",
                    "Kendall",
                    "Central",
                    "Harvard",
                    "Porter",
                    "Davis",
                    "Alewife"
            ));

            subway.put("Green", Arrays.asList(
                    "Government Center",
                    "Park Street",
                    "Boylston",
                    "Arlington",
                    "Copley",
                    "Hynes",
                    "Kenmore"
            ));

            subway.put("Orange", Arrays.asList(
                    "North Station",
                    "Haymarket",
                    "Park Street",
                    "State",
                    "Downtown Crossing",
                    "Chinatown",
                    "Back Bay",
                    "Forest Hills"
            ));
        }
    public int stopsBetweenStations(String startLine, String startStation, String endLine, String endStation){
        int start = subway.get(startLine).indexOf(startStation);
        int end = subway.get(endLine).indexOf(endStation);
        int stops;

        if (startLine.equals(endLine)){
            stops = Math.abs(start - end);
        }else {
            int parkStart = subway.get(startLine).indexOf("Park Street");
            int parkEnd = subway.get(endLine).indexOf("Park Street");

            int toPark = Math.abs(start - parkStart);
            int fromPark = Math.abs(parkEnd - end);
            stops = toPark + fromPark;
        }
        return stops;
    }
}
