import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld helloWorld = applicationContext.getBean(HelloWorld.class);
        HelloWorld helloWorld2 = applicationContext.getBean(HelloWorld.class);
        Cat cat = applicationContext.getBean(Cat.class);
        Cat cat2 = applicationContext.getBean(Cat.class);

        System.out.println(helloWorld.getMessage());
        System.out.println(helloWorld2.getMessage());
        System.out.println(cat.getSay());
        System.out.println(cat2.getSay());

        System.out.println("Сравнение бинов Hello_World: "+ (helloWorld == helloWorld2) );
        System.out.println("Сравнение бинов Cat: "+ (cat == cat2));
    }
}