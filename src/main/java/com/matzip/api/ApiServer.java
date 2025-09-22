package com.matzip.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import restaurant.Restaurant;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ApiServer {
    private static final String DATABASE_FILE = "restaurants.json";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            config.plugins.enableCors(cors->{
                cors.add(it->it.anyHost());
            });
        }).start(7070);
        System.out.println("API 서버가 시작되었습니다!");

        // API 의 가장 중요 부분!!
        app.post("/api/restaurants/simple",ctx->{
            try {
                // 1. 어떤 타입이든 다 받을수 있는 오브젝트 형태로 맵을 선언함
                Map<String, Object> request = ctx.bodyAsClass(Map.class);
                String name = (String) request.get("name");   // 캐스팅 : Object -> String
                int tasteScore = parseWithDefault(request.get("tasteScore"),3);
                int costScore = parseWithDefault(request.get("costScore"),3);
                int amountScore = parseWithDefault(request.get("amountScore"),3);
                int distance = parseWithDefault(request.get("distance"),0);

                // 2. JSON 파일 읽어서 리스트로 저장
                File dbFile = new File(DATABASE_FILE);
                List<Restaurant> restaurantList;

                // JSON 파일의 가게 리스트를 읽어옴
                if (dbFile.exists()) {
                    restaurantList = objectMapper.readValue(dbFile,new TypeReference<List<Restaurant>>() {});
                } else {
                    restaurantList = new ArrayList<>();
                }

                // 3. 새로운 가게를 리스트에 저장
                Restaurant newRestaurant = new Restaurant(name, tasteScore, costScore, amountScore, distance);
                restaurantList.add(newRestaurant);

                // 4. 업데이트된 리스트를 파일에 저장
                objectMapper.writeValue(dbFile, restaurantList);
                System.out.println("Saved name : " + name);
                ctx.status(201).json(newRestaurant); // 성공했다는 응답 보내기

            } catch (IOException e) {
                // 파일에 문제가 있으면 에러를 보냄
                System.err.println("An error occurred:");
                e.printStackTrace();
                ctx.status(500).result("Error saving to file.");
            }
        });


        app.get("/api/restaurants/recommend", ctx -> {
            try {
                // 1. Weights 값 받기
                double wTaste = Double.parseDouble(ctx.queryParam("wTaste"));
                double wCost = Double.parseDouble(ctx.queryParam("wCost"));
                double wAmount = Double.parseDouble(ctx.queryParam("wAmount"));
                double wDistance = Double.parseDouble(ctx.queryParam("wDistance"));

                // 2. JSON 파일 내부 restaurants 읽기
                File dbFile = new File(DATABASE_FILE);
                if (!dbFile.exists() || dbFile.length() == 0) {
                    ctx.status(404).result("No restaurants in the database.");
                    return;
                }
                List<Restaurant> restaurantList = objectMapper.readValue(dbFile, new TypeReference<>() {});

                // 3. 가장 높은 점수의 restaurant 찾기
                Restaurant bestRestaurant = null;
                double maxScore = -1.0;

                // 최고 점수 판별하기
                for (Restaurant restaurant : restaurantList) {
                    double currentScore = restaurant.calculateTotalScore(wTaste, wCost, wAmount, wDistance);
                    if (currentScore > maxScore) {
                        maxScore = currentScore;
                        bestRestaurant = restaurant;
                    }
                }

                // 4. 해당 restaurant 보내기
                if (bestRestaurant != null) {
                    ctx.json(bestRestaurant);
                } else {
                    ctx.status(404).result("Could not determine a best restaurant.");
                }

            } catch (Exception e) {
                ctx.status(500).result("Error during recommendation: " + e.getMessage());
            }
        });
    }

    private static int parseWithDefault(Object obj, int defaultValue) {
        if (obj == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(String.valueOf(obj));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

}
