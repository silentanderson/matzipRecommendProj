package matzip;

public class matzip2 {
    String name;
    int tasteScore;    // 맛 평가 점수 (0~5)
    int costScore;     // 가격 평가 점수 (0~5)
    int amountScore;    // 양 평가 점수 (0~5)

    public matzip2() {
        name = "모스키친";
        tasteScore = 2;
        costScore = 3;
        amountScore = 4;
    }

    void displayMatzip() {
        System.out.println("모스키친을 추천 드립니다!");
    }

    void displayMatzipReason() {
        System.out.println("왜냐하면, 당신이 선택한 기준인 양 이 제일 훌륭한 식당이기 때문입니다.");
    }
}
