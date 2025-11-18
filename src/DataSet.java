import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataSet {

    // Q1用の数値コレクション
    public List<Integer> q1 = new ArrayList<>( List.of(1,2,3,4,5,6) );

    // Q2用の文字コレクション
    public List<String> q2 = new ArrayList<>( List.of("dog","apple","cat") );

    // q4用の文字コレクション
    public List<String> q4 = new ArrayList<>( List.of("apple","banana","apple","orange") );

    // q5用の文字コレクション
    public Map<String, Integer> q5 = Map.of(
            "A", 10,
            "B", 5,
            "C", 20
    );

    // q6用の文字列
    public String q6 = "hello";

    // q7用の文字列
    public String q7 = "I love cat";

    // q8用の数字コレクション
    public List<Integer> q8 = new ArrayList<>( List.of(10, 20, 30, 40, 50) );

    // q9用のコレクション
    public List<User> q9 = new ArrayList<>( List.of(
            new User("Alice", 18),
            new User("Bob", 25),
            new User("Charlie", 30),
            new User("Diana", 15)
    ));


    public DataSet(){
        //
    }
}
