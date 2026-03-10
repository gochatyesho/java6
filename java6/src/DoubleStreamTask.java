import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class DoubleStreamTask {
    public static void main(String[] args) {
        Random random = new Random();

        OptionalDouble result = DoubleStream.of(3.5, 5.0, 6985.0, 42.123, 15.0, 25.5)
                .filter(n -> String.valueOf(n).endsWith("5") || String.valueOf(n).endsWith("5.0"))

                .boxed()
                .sorted(Comparator.comparingDouble((Double n) -> n % 3).reversed())

                .flatMap(n -> String.valueOf(n)
                        .replace(".", "")
                        .chars()
                        .filter(Character::isDigit)
                        .mapToObj(c -> (double) Character.getNumericValue(c)))

                .map(n -> n == 0 ? 0 : random.nextDouble() * n)
                
                .mapToDouble(Double::doubleValue)
                .max();

        result.ifPresent(System.out::println);
    }
}