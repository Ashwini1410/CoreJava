import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class Stream_ex1 {
    public String xyz ="Hello World Ex1" ;
    public void ST_eg1()
    {
        //Using a stream to filter and process elements.
        //The stream() method creates a stream from the list, filter() selects even numbers, and forEach() prints them.
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        nums.stream()
                .filter(n ->n % 2 == 0)
                .forEach(System.out::println);
        //System.out::println acts as a shorthand way to write a lambda expression that simply passes its argument to an existing method.
        //instead of names.forEach(name -> System.out.println(name));
    }
    public void ST_eg2()
    {
        //Intermediate Operations
        //Intermediate operations are the operations that transform a stream into another stream. These operations are lazy in nature, meaning they do not execute until a terminal operation is called.
        //The pipeline filters strings starting with S, converts them to uppercase, sorts them and collects the results into a list

        List<String> names = Arrays.asList("Java","Streams","State");

        List<String> result = names.stream()
                .filter(s -> s.startsWith("S"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println(result);


    }

    public void ST_eg3() {
        List<Integer> nums = Arrays.asList(10, 20, 30);

        System.out.println(nums.stream().count());
        System.out.println(nums.stream().anyMatch(n -> n > 20));
    }

    public void Filter_EvenNumber() {
        List<Integer> number = Arrays.asList(10,20,23,40,70,45,67,84);
        List<Integer> evenNunbers = new ArrayList<>();
        evenNunbers = number.stream().filter(n -> n%2==0).collect(Collectors.toList());
        System.out.println(evenNunbers);
    }

//    public void Filter_Map() {
//        List<Integer>numbers=Arrays.asList(10,20,23,40,70,45,67,84);
//        List<Integer>nums = new ArrayList<>();
//        nums = numbers.stream().map(n > n*3).collect(Collectors.toList());
//        System.out.println(nums);
//    }

}

