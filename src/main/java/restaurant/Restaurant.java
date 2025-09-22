package restaurant;

public class Restaurant {
    protected String name;
    protected int tasteScore;    // 맛 평가 점수 (0~5)
    protected int costScore;     // 가격 평가 점수 (0~5)
    protected int amountScore;    // 양 평가 점수 (0~5)
    protected int distance;    // 물리적인 거리 (m)

    // Constructors
    public Restaurant() {}

    public Restaurant(String name, int tasteScore, int costScore, int amountScore, int distance) {
        this.name = name;
        this.tasteScore = tasteScore;
        this.costScore = costScore;
        this.amountScore = amountScore;
        this.distance = distance;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTasteScore() {
        return tasteScore;
    }

    public void setTasteScore(int tasteScore) {
        this.tasteScore = tasteScore;
    }

    public int getCostScore() {
        return costScore;
    }

    public void setCostScore(int costScore) {
        this.costScore = costScore;
    }

    public int getAmountScore() {
        return amountScore;
    }

    public void setAmountScore(int amountScore) {
        this.amountScore = amountScore;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    // Advanced Methods
    // 맛집의 거리 기반으로 점수를 환산해주는 공식 (1~5 사이)
    private int getDistanceScore() {
        if (distance < 200) return 5;
        if (distance < 500) return 4;
        if (distance < 1000) return 3;
        if (distance < 2000) return 2;
        return 1;
    }

    // 사용자의 우선순위에 따른 최종 점수 계산
    public double calculateTotalScore(double weightTaste, double weightCost, double weightAmount, double weightDistance) {
        return (this.tasteScore * weightTaste) + (this.costScore * weightCost) + (this.amountScore * weightAmount) + (getDistanceScore() * weightDistance);
    }

    // 최종 추천해주는 기능
    public void displayMatzip() {
        System.out.println(name + "을 (를) 추천드립니다 !");
    }
}
