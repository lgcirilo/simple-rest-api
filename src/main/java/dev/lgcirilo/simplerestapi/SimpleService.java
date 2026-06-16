package dev.lgcirilo.simplerestapi;

import org.springframework.lang.NonNull;
import java.util.concurrent.ThreadLocalRandom;

public class SimpleService {
    @NonNull
    public static String getRandomName() {
        String random = ThreadLocalRandom.current()
                .ints(20, 'a', 'z' + 1)
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
        return random;
    }

    public static long getAge(Integer maxAge) {
        return Math.round(Math.random() * maxAge + 1);
    }
}
