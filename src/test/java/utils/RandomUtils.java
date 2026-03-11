package utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public class RandomUtils {
    static Faker faker = new Faker(new Locale("ru"));

    static public String getRandomPart(){
        return faker.options().option("MR 389571", "ZJ01-13-Z40 9A", "MR 389691");
    }
}
