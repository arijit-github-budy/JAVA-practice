import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Streams {
    public static class Product {

        private String name;
        private double price;
        private String category;

        // Constructor
        public Product(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }

        // Getter Methods
        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public String getCategory() {
            return category;
        }

        // Setter Methods
        public void setName(String name) {
            this.name = name;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        // toString Override
        @Override
        public String toString() {
            return "Product{" +
                    "name='" + name + '\'' +
                    ", price=" + price +
                    ", category='" + category + '\'' +
                    '}';
        }
    }

    public static void main(String[] args) {
        // Create stream from lists
        List<String> fruitLists = Arrays.asList("Banana", "Mango", "Apple", "Orange");
        Stream<String> fruitListStream = fruitLists.stream();
        fruitListStream.forEach(System.out::println);

        // create stream from hash set
        Set<String> fruitSets = new HashSet<>(fruitLists);
        Stream<String> fruitSetStream = fruitSets.stream();
        fruitSetStream.forEach(System.out::println);

        // Create stream from map
        Map<String, Integer> fruitMap = new HashMap<>();
        fruitMap.put("Banana", 10);
        fruitMap.put("Mango", 12);
        fruitMap.put("Apple", 14);
        fruitMap.put("Orange", 16);

        // Create stream from Map's entryset
        // Map doesn't have direct stream function
        Stream<Map.Entry<String, Integer>> mapEntryStream = fruitMap.entrySet().stream();
        mapEntryStream.forEach(System.out::println);

        // Create a stream from Map's keyset
        Stream<String> mapKeySetStream = fruitMap.keySet().stream();
        mapKeySetStream.forEach(System.out::println);

        // Create a stream from Map's valueset
        Stream<Integer> mapValueSetStream = fruitMap.values().stream();
        mapValueSetStream.forEach(System.out::println);

        // Create a stream from an array
        String[] strArray = { "Apple", "Mango", "Banana" };
        Stream<String> arrayStream = Arrays.stream(strArray);
        arrayStream.forEach(System.out::println);

        // Create a stream using Stream.of method
        Stream<String> ofStream = Stream.of("Apple", "Mango", "Banana");
        ofStream.forEach(System.out::println);
        Stream<Map.Entry<String, Integer>> ofStream2 = Stream.of(
                Map.entry("Apple", 10),
                Map.entry("Banana", 20),
                Map.entry("Orange", 30));
        ofStream2.forEach(entry -> {
            System.out.println(entry.getKey() + " " + entry.getValue());
        });

        // Using map
        List<String> fruits = Arrays.asList("Apple", "Mango", "Banana");
        Stream<String> fStream = fruits.stream();
        List<String> fLists = fStream
                .peek(element -> System.out.println("Before map() method: " + element))
                .map(entry -> entry.toUpperCase())
                .peek(element -> System.out.println("After map() method: " + element))
                .toList();
        System.out.println(fLists);

        // Using filter
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Stream<Integer> nStream = nums.stream();
        List<Integer> finalResult = nStream
                .filter(element -> element % 2 == 0)
                .limit(3)
                .toList();
        System.out.println(finalResult);

        // Using filter another way
        List<Product> products = new ArrayList<>();
        products.add(new Product("Phone", 999.99, "Electronics"));
        products.add(new Product("Shirt", 29.99, "Clothing"));
        products.add(new Product("TV", 1499.99, "Electronics"));
        products.add(new Product("TV", 1299.99, "Electronics"));
        products.add(new Product("Jeans", 59.99, "Clothing"));

        Stream<Product> pdStream = products.stream();
        List<Product> finaList = pdStream
                .filter(element -> element.getCategory().equals("Electronics"))
                .filter(element -> element.getPrice() > 1000)
                .map(element -> new Product(
                        element.getName().toUpperCase(),
                        element.getPrice(),
                        element.getCategory()))
                .toList();
        System.out.println(finaList);

        // String case
        List<String> words = Arrays.asList("Kamal", "Mamal", "Tamal", "Namal");
        words.stream().map(String::toUpperCase).toList().forEach(System.out::println);
        words.stream().map(String::toLowerCase).toList().forEach(System.out::println);

        // Find Average
        double average = Arrays.asList(10, 20, 30, 40, 50).stream().mapToInt(element -> element.intValue()).average()
                .getAsDouble();
        System.out.println(average);

        // Group products
        Map<String, List<Product>> groupMap = products.stream().collect(
                Collectors.groupingBy(element -> element.getCategory()));
        // Map<String, List<Product>> groupMap = products.stream().collect(
        // Collectors.groupingBy(Product::getCategory)
        // );
        System.out.println(groupMap);

        // Character frequency
        String inpString = "Hello world";

        // Conver string to ASCII value
        IntStream stream = inpString.chars();
        Map<Character, Long> characterIntMap = stream.mapToObj(
                // Covert ASCII to character
                c -> (char) c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(), // The element will be the key
                                // c -> c,
                                Collectors.counting() // Count the frequency
                        ));
        System.out.println(characterIntMap);

        Integer max = nums
                .stream()
                .mapToInt(Integer::intValue)
                .max()
                .getAsInt();
        System.out.println(max);

        // Find second larget number
        List<Integer> intNumbers = Arrays.asList(10, 20, 30, 50, 40, 50, 60);
        int SecondLargest = intNumbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(SecondLargest);

        // Find the sum of all digits of a number
        int inputs = 124568;

        int sum = String.valueOf(inputs)
                .chars()
                .map(ch -> Character.getNumericValue(ch))
                .sum();
        System.out.println(sum);

        // Reverse each word fo string
        String wordInputs = "Hellu my friend!";

        String[] splitArray = wordInputs.split(" ");
        String output = Stream.of(splitArray)
              .map(word -> new StringBuilder(word).reverse().toString())
              .collect(Collectors.joining(" "));

        System.out.println(output);

        // Sort by asc and dsc order
        List<String> results = words.stream()
                    .sorted(Comparator.reverseOrder())
                    .toList();
        System.out.println(results);

        // Sort products according price
        // List<Product> fnProducts = products.stream()
        //         .sorted(Comparator.comparing(Product::getPrice).reversed()).toList();  
        
        // 👉 Logic:
        // Price ascending (low → high)
        // Agar price same ho → Name A → Z
         List<Product> fnProducts = products.stream()
                .sorted(
                    Comparator.comparing(Product::getPrice)
                              .thenComparing(Product::getName) // thenComparing (only if price same)
                ).toList();     
        System.out.println(fnProducts); 
        
        // 👉 Logic:
        // Name Z → A (descending)
        // Agar name same ho → Price high → low
         List<Product> fnProducts2 = products.stream()
                .sorted(
                    Comparator.comparing(Product::getName)
                               .reversed()
                               .thenComparing(
                                  Comparator.comparing(Product::getPrice)
                                            .reversed()
                               ) // thenComparing (only if price same)
                ).toList();     
        System.out.println(fnProducts2); 

        Comparator<Product> produComparator = new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2){
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        };

        List<Product> fnProducts3 = products.stream()
                .sorted(produComparator).toList();   
        System.out.println(fnProducts3); 

        List<Product> fnProducts4 = products.stream()
                // .sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toList();   
        System.out.println(fnProducts4); 
    }
}