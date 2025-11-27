import java.util.HashMap;
import java.util.ArrayList;

public class Database {
    private HashMap<String, Object> db;
    private static Database DB;

    private Database() {
        db = new HashMap<>();
    }

    public static Database getDB() {
        if (DB == null) {
            DB = new Database();
        }
        return DB;
    }

    public ArrayList<Object> getAllMatchesByKey(String regex) {
        ArrayList<Object> Matches = new ArrayList<>();
        db.forEach((key, obj) -> {
            if (key.matches(regex)) {
                Matches.add(obj);
            }
        });
        return Matches;
    }

    // public ArrayList<Object> getAllMatches (String regex) {
    //     ArrayList<Object> results = new ArrayList<>();
    //     Pattern pattern = Pattern.compile(regex);

    //     for (Object value : db.values()) {
    //         if (pattern.matcher(value.toString()).matches()) {
    //             results.add(value);
    //         }
    //     }
    //     return results;
    // }

    public void addData(String key, Object o) {
        db.put(key, o);
    }

    public void remove(String key) {
        db.remove(key);
    }

    public void printAllData() {
        db.forEach((key, obj) -> {
            System.out.println(key + " : " + obj.toString());
        });
    }

    public static void main(String[] args) {

    }
}