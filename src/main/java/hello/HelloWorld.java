package hello;

import org.joda.time.LocalTime;

public class HelloWorld {
  public static void main(String[] args) {
    LocalTime currentTime = new LocalTime();
    System.out.println // TODO: Consider using a logging framework like SLF4J("The current local time is: " + currentTime);
    
    Greeter greeter = new Greeter();
    System.out.println // TODO: Consider using a logging framework like SLF4J(greeter.sayHello());
  }
}
