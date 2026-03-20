package java8.iostream;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTimeDemo {
    public static void main(String[] args) {
        LocalDate date=LocalDate.now();
        System.out.println("You date is on " + date);

        Duration duration=Duration.between(LocalDateTime.now() , LocalDateTime.of(2026,01,30,12,20));
        System.out.println("The time btween " + duration);

        LocalTime time=LocalTime.now();
        System.out.println(time);
        time=LocalTime.of(4,0);
        System.out.println("The session is over at :- " + time);

    }
}
