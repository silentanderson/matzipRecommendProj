package restaurant;

// Import the necessary JUnit classes
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RestaurantTest {
    @Test // This annotation marks the method as a test case
    @DisplayName("맛을 가장 중요하게 생각할 때 점수 계산이 정확해야 한다")
    void testCalculateTotalScore_WhenTasteIsMostImportant() {
        // 1. Arrange (준비): Create a restaurant and define the weights.
        // This restaurant is great for taste, but bad for everything else.
        // (taste=5, cost=1, amount=1, distance=3000m -> distanceScore=1)
        Restaurant restaurant = new Restaurant("맛최고집", 5, 1, 1, 3000);

        // 맛을 중시하는 사용자의 경우
        double wTaste = 5.0;
        double wCost = 1.0;
        double wAmount = 1.0;
        double wDistance = 1.0;

        // 2. Act (실행): Call the method we want to test.
        double actualScore = restaurant.calculateTotalScore(wTaste, wCost, wAmount, wDistance);

        // 3. Assert (검증): Check if the result is what we expect.
        // Expected score = (5 * 5.0) + (1 * 1.0) + (1 * 1.0) + (1 * 1.0) = 25 + 1 + 1 + 1 = 28.0
        double expectedScore = 28.0;

        // assertEquals checks if the actual score matches the expected score.
        // If they don't match, the test will fail.
        assertEquals(expectedScore, actualScore);
    }

    @Test
    @DisplayName("거리를 가장 중요하게 생각할 때 점수 계산이 정확해야 한다")
    void testCalculateTotalScore_WhenDistanceIsMostImportant() {
        // 1. Arrange
        // This restaurant is mediocre, but very close.
        // (taste=3, cost=3, amount=3, distance=150m -> distanceScore=5)
        Restaurant restaurant = new Restaurant("바로옆집", 3, 3, 3, 150);

        // 거리를 중시하는 사용자의 경우
        double wTaste = 1.0;
        double wCost = 1.0;
        double wAmount = 1.0;
        double wDistance = 5.0;

        // 2. Act
        double actualScore = restaurant.calculateTotalScore(wTaste, wCost, wAmount, wDistance);

        // 3. Assert
        // Expected score = (3 * 1.0) + (3 * 1.0) + (3 * 1.0) + (5 * 5.0) = 3 + 3 + 3 + 25 = 34.0
        double expectedScore = 34.0;

        assertEquals(expectedScore, actualScore);
    }
}
