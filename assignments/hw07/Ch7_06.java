import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;

class CityLocation {
    private String name;
    private int lon;
    private int lat;

    public CityLocation(String name, int lon, int lat) {
        this.name = name;
        this.lon = lon;
        this.lat = lat;
    }

    public String getName() {
        return name;
    }

    public int getLon() {
        return lon;
    }

    public int getLat() {
        return lat;
    }

    public void printDetailsIfMatch(String name){
        if(name.equals(this.name)){
            System.out.println(this.name+" "+this.lon+" "+this.lat);
        }
    }
}

public class Ch7_06 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        CityLocation[] cityArray = new CityLocation[4];

        HashMap<String, CityLocation> cityMap = new HashMap<String, CityLocation>();

        System.out.println("도시, 경도, 위도를 입력하세요.");
        for(int i=0; i<cityArray.length;i++){
            System.out.print(">>");
            String input = scanner.nextLine();
            StringTokenizer tokenizer = new StringTokenizer(input,",");

            String cityName = tokenizer.nextToken().trim();
            int longitude = Integer.parseInt(tokenizer.nextToken().trim());
            int latitude = Integer.parseInt(tokenizer.nextToken().trim());
            cityArray[i] = new CityLocation(cityName, longitude, latitude);

            cityMap.put(cityName, cityArray[i]); // HashMap에 삽입
        }

        Set<String> cityKeys = cityMap.keySet();
        Iterator<String> iterator = cityKeys.iterator();
        System.out.println("---------------------------------------");

        // HashMap 출력
        while(iterator.hasNext()){
            String cityName = iterator.next();
            CityLocation city = cityMap.get(cityName);
            System.out.println(city.getName()+" "+city.getLon()+" "+city.getLat());
        }

        System.out.println("---------------------------------------");

        while(true){
            System.out.print("도시 이름>>");
            String cityName = scanner.next();

            if(cityName.equals("그만"))
                break;
            CityLocation city = cityMap.get(cityName);
            if(city == null){
                System.out.println(cityName +"은/는 없는 도시 입니다.");
            }
            else
                city.printDetailsIfMatch(cityName);
        }
    }
}