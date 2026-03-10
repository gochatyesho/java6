import java.util.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class StringStreamTask {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("window", "water", "world", "wall", "watermelon", "wifi");

        List<String> result = words.stream()
                .sorted(Comparator.comparingLong(s -> s.chars().distinct().count()))

                .filter(s -> s.startsWith("w"))

                .flatMap(s -> Stream.of(
                        String.valueOf(s.length()),
                        s.length() >= 2 ? s.substring(s.length() - 2) : s
                ))

                .skip(2)

                .distinct()
                .collect(Collectors.toList());

        System.out.println(result);
    }
}