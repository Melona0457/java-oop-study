
abstract class PairMap {
    protected String keyArray[];
    protected String valueArray[];
    abstract String get(String key);
    abstract void put(String key, String value);
    abstract String delete(String key);
    abstract int length();
}

class Dictionary extends PairMap {
    private int count;

    public Dictionary(int size) {
        keyArray = new String[size];
        valueArray = new String[size];
        this.count = 0;
    }

    @Override
    public String get(String key) {
        for (int i = 0; i < keyArray.length; i++) {
            if (key.equals(keyArray[i])) {
                return keyArray[i];
            }
        }
        return null;
    }

    @Override
    public void put(String key, String value) {
        for (int i = 0; i < keyArray.length; i++) {
            if (key.equals(keyArray[i])) {
                keyArray[i] = key;
                valueArray[i] = value;
                return;
            }
        }
        keyArray[count] = key;
        valueArray[count] = value;
        count++;
    }

    @Override
    public String delete(String key) {
        for (int i = 0; i < keyArray.length; i++) {
            if (key.equals(keyArray[i])) {
                String value = valueArray[i];
                keyArray[i] = null;
                valueArray[i] = null;
                return value;
            }
        }
        return null;
    }

    @Override
    public int length() {
        return count;
    }
}

public class Ch5_10 {
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary(10);
        dictionary.put("김둘리", "자바");
        dictionary.put("고길동", "파이썬");
        dictionary.put("고길동", "C++");
        System.out.println("고길동의 값은 " + dictionary.get("고길동"));
        System.out.println("김둘리의 값은 " + dictionary.get("김둘리"));
        dictionary.delete("김둘리");
        System.out.println("김둘리의 값은 " + dictionary.get("김둘리"));
    }
}
