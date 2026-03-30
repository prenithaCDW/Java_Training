import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer; 
import java.util.function.Function; 
import java.util.function.Predicate; 
import java.util.function.Supplier;

@FunctionalInterface
interface StringCombiner{
    String combine(String s1,String s2);
}

class LambdaExercise{
    /** 
     * @param args
     */
    public static void main(String[] args){
        //test-boolean
        List<String> products=Arrays.asList("Smartphone","Socks","TV","Desk","Headphones");
        BiFunction<String,Integer,Predicate<String>>  predicateGenerate=(prefix,length)->(s->s.startsWith(prefix)||s.length()>length);
        Predicate<String> createProductFilter=predicateGenerate.apply("D",7);
        System.out.println("Filtered Products using lambda generated lambda:");
        products.stream().filter(createProductFilter).forEach(System.out::println);

        Predicate<String> productFilter=s->(s.startsWith("S")||(s.length()>5));
        System.out.println("Filtered Products:");
        products.stream().filter(productFilter).forEach(System.out::println);

        //apply,andThen,compose,identity
        List<Double> pricesUSD = Arrays.asList(9.99, 25.50, 100.0, 4.99);
        Function<Double,Double> usdToEur=a->a*0.93;
        System.out.println("Prices in Euros");
        pricesUSD.stream().map(usdToEur).forEach(System.out::println);

        //accept,andThen
        List<String> employees = Arrays.asList("Alice", "Bob", "Charlie", "David");
        Consumer<String> employeePrinter=e->System.out.println("EMPLOYEE: "+e.toUpperCase());
        System.out.println("Employee Roster:");
        employees.forEach(employeePrinter);

        //get
        Supplier<Integer> discountSupplier = ()->(int)(5+Math.random()*10);
        System.out.println("Generated Discount:"+discountSupplier.get());

        StringCombiner combineWithSpace=(s1,s2)->s1+" "+s2;
        StringCombiner combineWithCaps=(s1,s2)->s1+" "+s2.toUpperCase();
        System.out.println(combineWithSpace.combine("Hello","World"));
        System.out.println(combineWithCaps.combine("Hello","World"));
    }
}