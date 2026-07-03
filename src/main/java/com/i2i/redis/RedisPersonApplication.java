package com.i2i.redis;

import com.google.gson.Gson;
import redis.clients.jedis.Jedis;

public final class RedisPersonApplication {

    private static final String REDIS_HOST = "localhost";
    private static final int REDIS_PORT = 6379;
    private static final int PERSON_COUNT = 10_000;

    private RedisPersonApplication() {
    }

    public static void main(String[] args) {

        // Gson converts Java objects to JSON
        Gson gson = new Gson();

        
        try (Jedis jedis = new Jedis(REDIS_HOST, REDIS_PORT)) {

            
            System.out.println("Redis connection: " + jedis.ping());

            // Insert and retrieve persons
            insertPersons(jedis, gson);
            retrievePersons(jedis, gson);
        }
    }

    private static void insertPersons(Jedis jedis, Gson gson) {

        // Create and insert 10,000 Person objects
        for (int index = 1; index <= PERSON_COUNT; index++) {

            Person person = new Person(
                    index,
                    "Person " + index,
                    18 + index % 50
            );

            
            String key = "person:" + person.getId();

            // Convert Person object to JSON
            String json = gson.toJson(person);

           
            jedis.set(key, json);
        }

        System.out.println(PERSON_COUNT + " Person objects inserted.");
    }

    private static void retrievePersons(Jedis jedis, Gson gson) {

       
        for (int index = 1; index <= PERSON_COUNT; index++) {

            String key = "person:" + index;

            // Get JSON data from Redis
            String json = jedis.get(key);

            if (json == null) {
                continue;
            }

            // Convert JSON back to Person object
            Person person = gson.fromJson(json, Person.class);

            if (index <= 5 || index > PERSON_COUNT - 5) {
                System.out.println(person);
            }
        }

        System.out.println(PERSON_COUNT + " Person objects retrieved.");
    }
}