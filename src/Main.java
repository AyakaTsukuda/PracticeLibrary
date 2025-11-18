import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;


public class Main {
    public static void main(String[] args){

        /*
            【Lv.1：Collections / ArrayList に慣れる問題】
        */
        // Q1. 数値のリストの中から偶数だけ抽出し、新しいリストとして返しなさい。
            /* 使用：ArrayList, List, Collections 不使用でも OK */
            /* 例：[1,2,3,4,5,6] → [2,4,6] */

            System.out.println("問題1の回答");

            DataSet input1 = new DataSet(); // 課題のCollectionを取得
            List<Integer> res = evenNumbersGenerator(input1.q1); // 偶数リストを生成
            for(Integer number: res){
                System.out.println(number);
            }


        // Q2. 文字列リストをアルファベット順に並べ替えなさい。
            /* 使用：Collections.sort() */
            /* 例：["dog","apple","cat"] → ["apple","cat","dog"] */

            System.out.println("問題2の回答");

            DataSet input2 = new DataSet();
            List<String> res2 = input2.q2.stream().sorted().toList(); // ソートを掛けて並べ替え後のリストを返す
                // Java16以前のバージョンなら .collect(Collectors.toList()); でいける
            res2.forEach(System.out::println); // Java8以降ならこの書き方が使える



        // Q3. リスト内の最大値と最小値を求めなさい。
            /* 使用：Collections.max(), Collections.min() */
            System.out.println("問題3の回答");
            System.out.println("最大値: "+ Collections.max( input1.q1 ));
            System.out.println("最小値: "+ Collections.min( input1.q1 ));
                // リストが空だとエラーがでるので、実務では if( list==null || isEmpty() ) とかでチェック掛けてください



        /*
            【Lv.2：Map に慣れる問題】
        */
        // Q4. 単語が何回出てきたかを Map で数えなさい。
            /* 例：["apple","banana","apple","orange"] → {apple=2, banana=1, orange=1} */
            /* 使用：HashMap<String,Integer> */

            System.out.println("問題4の回答");
            DataSet input4 = new DataSet();
            countWordsGenerator(input4.q4)
                    .forEach((word, count) -> System.out.println( word + "=" + count ));


        // Q5. Map の中で最も値が大きいキーを求めなさい。
            /* 例：{A=10, B=5, C=20} → 返すべきは "C" */
            System.out.println("問題5の回答");
            DataSet input5 = new DataSet();
            Map<String, Integer> map = input5.q5;
            Optional<String> res5 = map.entrySet().stream()
                    .max( Comparator.comparing(Map.Entry::getValue) )
                    .map( Map.Entry::getKey );
            System.out.println(res5.get());


        /*
            【Lv.3：文字列操作（String / StringBuilder）】
        */
        // Q6. 文字列を逆順にしなさい。
            /* 使用：StringBuilder.reverse()   例："hello" → "olleh" */
            System.out.println("問題6の回答");
            DataSet input6 = new DataSet();
            String res6 = new StringBuilder(input6.q6).reverse().toString();
            System.out.println(res6);


        // Q7. 文章から指定の単語を別の単語に置換しなさい。
            /* 使用：String.replaceAll()  例："I love cat" → "I love dog" */
            System.out.println("問題7の回答");
            DataSet input7 = new DataSet();
            String res7 = input7.q7.replaceAll("cat", "dog");
            System.out.println(res7);


        /*
            【Lv.4：ストリーム（Stream API）】
        */
        // Q8. 数値リストから平均値を求めなさい。
            /* 使用：stream().mapToInt().average() */
            System.out.println("問題8の回答");
            DataSet input8 = new DataSet();
            OptionalDouble res8 = input8.q8.stream().mapToInt(Integer::intValue).average();
            System.out.println(res8.getAsDouble());


        // Q9. オブジェクトリストから、特定条件の要素だけ抽出しなさい。
            /* 例：age > 20 の User だけ抽出 */
            System.out.println("問題9の回答");
            DataSet input9 = new DataSet();
            List<User> res9 = input9.q9.stream()
                    .filter( user -> user.getAge() > 20) // フィルターを掛けてstreamで返す
                    .collect( Collectors.toList() ); // streamをListに変換

            for(User user: res9){
                System.out.println(user.getName()+":"+user.getAge());
            }


        // Q10. テキストファイルを読み取り、行数を数えなさい。
            /* 使用：Files.readAllLines() */
            Path filePath = Paths.get("sample.txt");

            try {
                List<String> lines = Files.readAllLines(filePath);
                System.out.println(lines.size());

            } catch (IOException e) {
                System.err.println("ファイルの読み込み中にエラーが発生しました: " + e.getMessage());
            }

    }


    // Q1の回答メソッド
    public static List<Integer> evenNumbersGenerator(List<Integer> numbers){
        return numbers.stream()
                    .filter(i -> i % 2 == 0) // 偶数を抽出
                    .toList(); // 抽出した数字でリストを作る
    }




    // Q4の回答メソッド
    public static Map<String, Long> countWordsGenerator(List<String> words){
        return words.stream()
                .collect( Collectors.groupingBy(
                        word -> word, // apple -> [apple, apple], banana -> [banana]...
                        Collectors.counting() // apple -> 2, banana -> 1...
                ));
    }


}
